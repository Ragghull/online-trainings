package com.repository;

import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.dto.ResourceDto;
import com.dto.TeamCostDto;
import com.model.Budget;
import com.model.CloudAccount;
import com.model.CostRecord;
import com.model.Resource;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// SQL for the analyst menu
public class AnalystRepository {


    // Option 1: INSERT a cloud account
    public boolean addCloudAccount(CloudAccount account) {
        try (Connection con = DBConnection.dbConnect()) {   // opens the connection and closes it automatically
            String sql = "INSERT INTO cloud_account(provider, account_name) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, account.getProvider());
            ps.setString(2, account.getAccountName());
            return ps.executeUpdate() > 0;   // gives the number of rows saved, more than 0 means it worked

        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
            return false;
        }
    }

    // Option 2: SELECT all resources
    // LEFT JOIN keeps resources without a team, COALESCE shows them as UNTAGGED
    public List<ResourceDto> getAllResources() {
        List<ResourceDto> resources = new ArrayList<>();   // empty list to store the rows

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    SELECT r.id, r.resource_name, r.resource_type, c.account_name,
                           COALESCE(t.team_name, 'UNTAGGED') AS team_name
                    FROM resource r
                    JOIN cloud_account c ON r.cloud_account_id = c.id
                    LEFT JOIN team t ON r.team_id = t.id
                    ORDER BY r.id
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();   // runs the SELECT, rs holds the rows

            while (rs.next()) {   // moves to the next row, false when no rows are left
                ResourceDto dto = new ResourceDto(   // one row becomes one object
                        rs.getInt("id"),   // reads a column by its name
                        rs.getString("resource_name"),
                        rs.getString("resource_type"),
                        rs.getString("account_name"),
                        rs.getString("team_name"));
                resources.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
        }

        return resources;
    }

    // Option 3: INSERT a resource. team_id is empty, so it is untagged
    public boolean addResources(Resource resource) {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = "INSERT INTO resource(resource_name, resource_type, cloud_account_id) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, resource.getResourceName());
            ps.setString(2, resource.getResourceType());
            ps.setLong(3, resource.getCloudAccount().getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            IO.println("Resource not added " + e.getMessage());
            return false;
        }
    }

    // Option 4: UPDATE the team of a resource.
    public boolean tagResources(long resource_id, long team_id) {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = "UPDATE resource SET team_id = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, team_id);
            ps.setLong(2, resource_id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            IO.println("Resource not tagged " + e.getMessage());
            return false;
        }
    }

    // Option 5: INSERT the cost of one day, then check the budget
    public boolean addCostRecord(CostRecord record) {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = "insert into cost_record(resource_id, cost_date, amount, avg_utilisation) values(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, record.getResource().getId());
            ps.setDate(2, Date.valueOf(record.getCostDate()));   // Java date to SQL date
            ps.setDouble(3, record.getAmount());
            ps.setDouble(4, record.getAvgUtilisation());

            int rows = ps.executeUpdate();
            if (rows > 0) {   // check the budget only if the cost is saved
                CallableStatement cs = con.prepareCall("{CALL check_budget(?,?)}");   // saves an alert if the threshold is crossed
                cs.setLong(1, record.getResource().getId());
                cs.setDate(2, Date.valueOf(record.getCostDate()));
                cs.execute();
            }
            return rows > 0;
        } catch (SQLException e) {
            IO.println("Cost Record not added " + e.getMessage());
            return false;
        }
    }

    // Option 6: total cost of each team
    // SUM adds the amounts, GROUP BY makes one total for each team
    public List<TeamCostDto> getCostByTeam() {
        List<TeamCostDto> teamcost = new ArrayList<>();   // empty list to store the rows

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """ 
                                SELECT COALESCE(t.team_name, 'UNALLOCATED') AS team_name,
                                SUM(c.amount) AS total_cost
                                FROM cost_record c
                                JOIN resource r ON c.resource_id = r.id
                                LEFT JOIN team t ON r.team_id = t.id
                                GROUP BY t.team_name;
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();   // runs the SELECT, rs holds the rows

            while (rs.next()) {   // moves to the next row, false when no rows are left
                TeamCostDto dto = new TeamCostDto(   // one row becomes one object
                        rs.getString("team_name"),
                        rs.getDouble("total_cost")
                );
                teamcost.add(dto);   // puts the object in the list
            }
        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
        }

        return teamcost;
    }

    // Option 7: INSERT the budget. If the team already has one, UPDATE it
    public boolean setBudget(Budget budget) {

        try (Connection con = DBConnection.dbConnect()) {
            String sql = "INSERT INTO budget(team_id, monthly_limit, threshold_pct) VALUES(?,?,?) ON DUPLICATE KEY UPDATE monthly_limit = ?, threshold_pct = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1, budget.getTeam().getId());
            ps.setDouble(2, budget.getMonthlyLimit());
            ps.setInt(3, budget.getThresholdPct());
            ps.setDouble(4, budget.getMonthlyLimit());   // 4th and 5th ? are for the UPDATE
            ps.setInt(5, budget.getThresholdPct());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
            return false;
        }
    }

    // Option 8: SELECT all alerts with the team name
    public List<AlertDto> getAllAlerts() {
        List<AlertDto> alerts = new ArrayList<>();   // empty list to store the rows

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """ 
                    SELECT t.team_name, a.message, a.alert_date
                    FROM alert a
                    JOIN team t ON a.team_id = t.id
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();   // runs the SELECT, rs holds the rows

            while (rs.next()) {   // moves to the next row, false when no rows are left
                AlertDto dto = new AlertDto(   // one row becomes one object
                        rs.getString("team_name"),
                        rs.getString("message"),
                        rs.getDate("alert_date").toLocalDate()   // SQL date to Java date
                );
                alerts.add(dto);   // puts the object in the list
            }
        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
        }

        return alerts;
    }

    // Option 9: create a recommendation if the average utilisation is below 20
    // HAVING checks the average after GROUP BY
    // NOT IN skips resources that already have a recommendation
    public int generateRecommendations() {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """ 
                    INSERT INTO recommendation(resource_id, reason)
                    SELECT resource_id, CONCAT('Average utilisation is only ', AVG(avg_utilisation), '%')
                    FROM cost_record
                    GROUP BY resource_id
                    HAVING AVG(avg_utilisation) < 20
                    AND resource_id NOT IN (SELECT resource_id FROM recommendation);
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeUpdate();   // gives how many recommendations were created
        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
            return 0;
        }

    }

    // Option 10: SELECT all recommendations with resource and team name
    public List<RecommendationDto> getAllRecommendations() {
        List<RecommendationDto> recommendations = new ArrayList<>();   // empty list to store the rows

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    SELECT rec.id, r.resource_name,
                           COALESCE(t.team_name, 'UNTAGGED') AS team_name,
                           rec.reason, rec.status
                    FROM recommendation rec
                    JOIN resource r ON rec.resource_id = r.id
                    LEFT JOIN team t ON r.team_id = t.id
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();   // runs the SELECT, rs holds the rows

            while (rs.next()) {   // moves to the next row, false when no rows are left
                RecommendationDto dto = new RecommendationDto(   // one row becomes one object
                        rs.getInt("id"),
                        rs.getString("resource_name"),
                        rs.getString("team_name"),
                        rs.getString("reason"),
                        rs.getString("status")
                );
                recommendations.add(dto);   // puts the object in the list
            }
        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
        }

        return recommendations;
    }
}
