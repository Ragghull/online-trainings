package com.controller;

import com.dao.TeamOwnerDao;
import com.dao.impl.TeamOwnerDaoImpl;
import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.exception.InvalidInputException;

import java.util.List;
import java.util.Scanner;

// Team owner menu: reads the input and prints the result
public class TeamOwnerController {

    TeamOwnerDao teamOwnerDao = new TeamOwnerDaoImpl();
    Scanner sc = new Scanner(System.in);

    // Shows the menu until the user enters 0
    // username = the owner who logged in
    public void process(String username) {
        while (true) {
            IO.println("------ Team Owner MENU ------");
            IO.println("1. My alerts");
            IO.println("2. My recommendations");
            IO.println("3. Update a recommendation");
            IO.println("0. Logout");
            String choice = sc.nextLine().trim();
            if (choice.equals("0")) break;

            try {
                switch (choice) {
                    case "1" -> getMyAlerts(username);
                    case "2" -> getMyRecommendations(username);
                    case "3" -> updateRecommendation(username);
                    default -> IO.println("Invalid choice");
                }
            } catch (InvalidInputException e) {   // a value is not allowed
                IO.println(e.getMessage());
            } catch (NumberFormatException e) {   // letters were entered instead of a number
                IO.println("check the data type");
            }
        }
    }

    // Option 1: show my team's alerts
    private void getMyAlerts(String username) {
        List<AlertDto> alerts = teamOwnerDao.getMyAlerts(username);

        if (alerts.isEmpty()) {
            IO.println("No alerts for your team");
        }
        for (AlertDto a : alerts) {
            IO.println(a);
        }
    }

    // Option 2: show my team's recommendations
    private void getMyRecommendations(String username) {
        List<RecommendationDto> recommendations = teamOwnerDao.getMyRecommendations(username);

        if (recommendations.isEmpty()) {
            IO.println("No recommendations for your team");
        }
        for (RecommendationDto r : recommendations) {
            IO.println(r);
        }
    }

    // Option 3: mark a recommendation as DONE or IGNORED
    private void updateRecommendation(String username)
    {
        IO.println("Enter id");
        long id = Long.parseLong(sc.nextLine().trim());
        IO.println("enter status");
        String status = sc.nextLine().trim().toUpperCase();

        if (teamOwnerDao.updateRecommendation(username,id,status)) {
            IO.println("Recommendation updated");
        } else {
            IO.println("Recommendation not updated");
        }
    }
}
