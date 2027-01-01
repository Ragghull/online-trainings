package com.controller;

import com.dao.AnalystDao;
import com.dao.impl.AnalystDaoImpl;
import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.dto.ResourceDto;
import com.dto.TeamCostDto;
import com.exception.InvalidInputException;
import com.model.Budget;
import com.model.CloudAccount;
import com.model.CostRecord;
import com.model.Resource;
import com.model.Team;
import com.repository.AnalystRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

// Analyst menu: reads the input and prints the result
public class AnalystController {

    AnalystDao analystDao = new AnalystDaoImpl();
    Scanner sc = new Scanner(System.in);

    // Shows the menu until the user enters 0
    public void process() {
        while (true) {
            IO.println("------ ANALYST MENU ------");
            IO.println("1. Add cloud account");
            IO.println("2. Fetch all Resources");
            IO.println("3. Add new Resource");
            IO.println("4. Tag Resource to a Team");
            IO.println("5. Add Cost Record");
            IO.println("6. Fetch cost per team");
            IO.println("7. Set team budget");
            IO.println("8. Alerts");
            IO.println("9. Generate Recommendations");
            IO.println("10. View Recommendations");
            IO.println("0. Logout");
            String choice = sc.nextLine().trim();
            if (choice.equals("0")) break;

            try {
                switch (choice) {
                    case "1" -> addCloudAccount();
                    case "2" -> getAllResources();
                    case "3" -> addResources();
                    case "4" -> tagResources();
                    case "5" -> addCostRecord();
                    case "6" -> getCostByTeam();
                    case "7" -> setBudget();
                    case "8" -> getAllAlerts();
                    case "9" -> generateRecommendations();
                    case "10" -> getAllRecommendations();
                    default -> IO.println("Invalid choice");
                }
            } catch (InvalidInputException e) {   // a value is not allowed
                IO.println(e.getMessage());
            } catch (NumberFormatException e) {   // letters were entered instead of a number
                IO.println("check the data type");
            } catch (DateTimeParseException e) {   // the date format is wrong
                IO.println("Date must be like 2026-12-26");
            }
        }
    }

    // Option 1: add a cloud account
    private void addCloudAccount() {
        IO.println("Provider (AWS / AZURE / GCP)");
        String provider = sc.nextLine().trim().toUpperCase();
        IO.println("Account name");
        String accountName = sc.nextLine().trim();

        CloudAccount account = new CloudAccount(0, provider, accountName);
        if (analystDao.addCloudAccount(account)) {
            IO.println("Cloud account added");
        } else {
            IO.println("Cloud account not added");
        }
    }

    // Option 2: show all resources
    private void getAllResources() {
        List<ResourceDto> resources = analystDao.getAllResources();

        if (resources.isEmpty()) {
            IO.println("No resources found");
        }
        for (ResourceDto r : resources) {
            IO.println(r);
        }
    }

    // Option 3: add a resource
    private void addResources()
    {
        IO.println("resource_type (VM / DATABASE / STORAGE)");
        String resource_type = sc.nextLine().trim().toUpperCase();
        IO.println("Resource name");
        String resourceName = sc.nextLine().trim();
        IO.println("Cloud Account id");
        long cloud_account_id = Long.parseLong(sc.nextLine().trim());   // changes text to a number

        CloudAccount account = new CloudAccount();
        account.setId(cloud_account_id);   // only the id is needed here

        Resource resource = new Resource(0, resourceName, resource_type, account, null);   // null = no team yet
        if (analystDao.addResources(resource)) {
            IO.println("Resources are added successfully");
        } else {
            IO.println("Resources are failed to be added");
        }
    }


    // Option 4: give a resource to a team
    private void tagResources()
    {
        IO.println("Resource id");
        long resourceId = Long.parseLong(sc.nextLine().trim());
        IO.println("Team id");
        long teamId = Long.parseLong(sc.nextLine().trim());

        if (analystDao.tagResources(resourceId, teamId)) {
            IO.println("Resource tagged");
        } else {
            IO.println("Resource not tagged");
        }
    }

    // Option 5: add the cost of one day
    private void addCostRecord() {
        IO.println("Resource id");
        long resourceId = Long.parseLong(sc.nextLine().trim());
        IO.println("Date (yyyy-mm-dd)");
        LocalDate costDate = LocalDate.parse(sc.nextLine().trim());   // changes text to a date
        IO.println("Amount");
        double amount = Double.parseDouble(sc.nextLine().trim());
        IO.println("Average utilisation (0 to 100)");
        double avgUtilisation = Double.parseDouble(sc.nextLine().trim());

        Resource resource = new Resource();
        resource.setId(resourceId);   // only the id is needed here

        CostRecord record = new CostRecord(0, resource, costDate, amount, avgUtilisation);
        if (analystDao.addCostRecord(record)) {
            IO.println("Cost record added");
        } else {
            IO.println("Cost record not added");
        }
    }

    // Option 6: show the total cost of each team
    private void getCostByTeam() {
        List<TeamCostDto> team_cost = analystDao.getCostByTeam();

        if (team_cost.isEmpty()) {
            IO.println("Team spending is null");
        }
        for (TeamCostDto r : team_cost) {
            IO.println(r);
        }
    }

    // Option 7: set the monthly budget of a team
    private void setBudget() {
        IO.println("Team id");
        long teamId = Long.parseLong(sc.nextLine().trim());
        IO.println("Monthly limit");
        double monthlyLimit = Double.parseDouble(sc.nextLine().trim());
        IO.println("Alert threshold % (1 to 100)");
        int thresholdPct = Integer.parseInt(sc.nextLine().trim());

        Team team = new Team();
        team.setId(teamId);   // only the id is needed here

        Budget budget = new Budget(0, team, monthlyLimit, thresholdPct);
        if (analystDao.setBudget(budget)) {
            IO.println("Budget saved");
        } else {
            IO.println("Budget not saved");
        }
    }


    // Option 8: show all alerts
    private void getAllAlerts() {
        List<AlertDto> alerts = analystDao.getAllAlerts();

        if (alerts.isEmpty()) {
            IO.println("No alerts");
        }
        for (AlertDto r : alerts) {
            IO.println(r);
        }
    }

    // Option 9: create recommendations and show how many
    private void generateRecommendations()
    {
        int count = analystDao.generateRecommendations();
        IO.println(count + " Recommendations created");
    }

    // Option 10: show all recommendations
    private void getAllRecommendations() {
        List<RecommendationDto> recommendations = analystDao.getAllRecommendations();

        if (recommendations.isEmpty()) {
            IO.println("No recommendations");
        }
        for (RecommendationDto r : recommendations) {
            IO.println(r);
        }
    }
}
