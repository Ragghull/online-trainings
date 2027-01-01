package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.exception.SignUpException;
import com.model.Contact;
import com.model.Team;
import com.model.User;

import java.util.Scanner;

// Handles login and sign up
public class AuthController {

    AuthDao authDao = new AuthDaoImpl();   // interface type, class object (polymorphism)
    Scanner sc = new Scanner(System.in);
    AnalystController analystController = new AnalystController();
    TeamOwnerController teamOwnerController = new TeamOwnerController();


    public void displayMenu()
    {
        IO.println("1. Login");
        IO.println("2. Sign-Up");
        IO.println("0. Exit");
        IO.println("Enter your choice (0, 1 or 2):");
    }

    // Reads the username and password, then opens the menu for that role
    public void login()
    {
        IO.println("Username");
        String username = sc.nextLine();
        IO.println("Password");
        String password = sc.nextLine();

        try {

            Role role = authDao.login(username, password);
            switch (role) {   // the role decides which menu opens
                case ANALYST -> {
                    IO.println("welcome to Analyst Menu");
                    analystController.process();
                }
                case TEAM_OWNER -> {
                    IO.println("Welcome to Team Owner menu");
                teamOwnerController.process(username);   // username is needed to show only his team
                }
            }
        }
                catch(InvalidCredentialsException e) {   // wrong username or password
                IO.println(e.getMessage());
        }

        }

        // Creates a new team owner with his contact and team
        public void signUp()
        {
            IO.println("Team name");
            String teamName = sc.nextLine();
            IO.println("Username");
            String username = sc.nextLine();
            IO.println("Password");
            String password = sc.nextLine();
            IO.println("Phone");
            String phone = sc.nextLine();
            IO.println("Email");
            String email = sc.nextLine();


            User user = new User(username, password, Role.TEAM_OWNER, true);   // sign up is only for team owners
            Contact contact = new Contact(0, phone, email);   // id is 0 because MySQL creates it
            Team team = new Team(0, teamName, user, contact);   // team holds the user and the contact (HAS-A)

            try {
                authDao.signUp(team);
                IO.println("Sign up success, please login");
            } catch (SignUpException e) {
                IO.println(e.getMessage());
            }
        }
    }
