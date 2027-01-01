package com.main;

import com.controller.AuthController;

import java.util.Scanner;


public class FinOpsApp {

    void main()
    {
        Scanner sc = new Scanner(System.in);
        AuthController authController = new AuthController();
        while(true)
        {

            authController.displayMenu();
            int ans = sc.nextInt();

            if (ans == 0) break;
            switch (ans) {
                case 1 -> authController.login();
                case 2 -> authController.signUp();
                default -> IO.println("Invalid choice");
            }
        }
    }
}
