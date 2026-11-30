package com.example;

import java.util.Scanner;

public class Main {
    static Scanner appScanner = new Scanner(System.in);

    public static void inputNewUser() {
        System.out.println("Enter new username: ");
        String username = appScanner.nextLine();
        System.out.println("Enter new password: ");
        String password = appScanner.nextLine();
        Auth.registerUser(username, password);
    }

    public static void loginNewUser() {
        System.out.println("Enter username: ");
        String username = appScanner.nextLine();
        System.out.println("Enter new password: ");
        String password = appScanner.nextLine();
        Auth.loginUser(username, password);
    }
    
    public static void main(String[] args) {
        boolean isAppRunning = true;
        int option;

        while(isAppRunning) {
            System.out.println("Banking app");
            System.out.println("-------------------");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            option = appScanner.nextInt();
            appScanner.nextLine();

            switch (option) {
                case 1 -> inputNewUser();
                case 2 -> loginNewUser();
                case 3 -> isAppRunning = false;
                default -> System.out.println("Invalid option, pick 1-3");
            }
        }
        appScanner.close();
    }
}