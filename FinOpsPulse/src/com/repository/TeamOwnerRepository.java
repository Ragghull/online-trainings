package com.repository;

import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// SQL for the team owner menu
// WHERE u.username = ? shows only the data of the logged in owner
public class TeamOwnerRepository {

    // Option 1: SELECT my team's alerts
    public List<AlertDto> getMyAlerts(String username) {
        List<AlertDto> alerts = new ArrayList<>();   // empty list to store the rows

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """ 
                    SELECT t.team_name, a.message, a.alert_date
                    FROM alert a
                    JOIN team t ON a.team_id = t.id
                    JOIN user u ON t.user_id = u.id
                    WHERE u.username = ?
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);   // fills the ? with the logged in owner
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

    // Option 2: SELECT my team's recommendations
    public List<RecommendationDto> getMyRecommendations(String username) {
        List<RecommendationDto> recommendations = new ArrayList<>();   // empty list to store the rows

        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    SELECT rec.id, r.resource_name, t.team_name, rec.reason, rec.status
                    FROM recommendation rec
                    JOIN resource r ON rec.resource_id = r.id
                    JOIN team t ON r.team_id = t.id
                    JOIN user u ON t.user_id = u.id
                    WHERE u.username = ?
                    """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);   // fills the ? with the logged in owner
            ResultSet rs = ps.executeQuery();   // runs the SELECT, rs holds the rows

            while (rs.next()) {   // moves to the next row, false when no rows are left
                RecommendationDto dto = new RecommendationDto(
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

    // Option 3: UPDATE the status
    // The joins check that the recommendation belongs to this owner
    public boolean updateRecommendation(String username, long id, String status)
    {
        try (Connection con = DBConnection.dbConnect()) {
                String sql = """
                        UPDATE recommendation rec
                        JOIN resource r ON rec.resource_id = r.id
                        JOIN team t ON r.team_id = t.id
                        JOIN user u ON t.user_id = u.id
                        SET rec.status = ?
                        WHERE rec.id = ? AND u.username = ?
                        """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setLong(2,id);
            ps.setString(3, username);
            return ps.executeUpdate() > 0;   // 0 rows means it is not his recommendation
        } catch (SQLException e) {
            IO.println("Database problem: " + e.getMessage());
            return false;        }
    }
}
