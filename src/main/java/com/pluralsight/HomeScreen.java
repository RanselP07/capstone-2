package com.pluralsight;

import java.util.Scanner;

// This class handles the initial menu screen called "Home Screen".
public class HomeScreen {
    //region ---Home Screen---
    // Display the home screen menu.
    public static void menu() {
        Scanner myScanner = new Scanner(System.in);
        boolean exit = false;
        String confirmMenu = """
                ------------------
                |  CONFIRMATION  |
                ------------------
                |o 1) Yes        |
                |o 2) No         |
                ------------------
                """;

        do {
            System.out.println("WELCOME TO JAVA DOMINICAN EMPANADAS");

            // Prints the confirmation menu.
            System.out.print(confirmMenu);

            // Prompt the user to answer if they would like to order or exit.
            System.out.print("Would you like to start order? (yes/no): ");
            String userInput = myScanner.nextLine().toLowerCase();

            // If to handle an empty string from the user.
            if (userInput.isEmpty()) {
                System.out.println("Input cannot be empty, enter Yes/No");
                continue;
            }

            // Routes valid input to start a new order or to exit the application.
            switch (userInput) {
                case "1", "yes" -> {
                    OrderScreen.menu();
                }
                case "2", "no" -> {
                    System.out.print("Thanks for coming! Have a great day.");
                    exit = true;
                }
                // This default handle any other invalid input.
                default -> {
                    System.out.println("Invalid Input, please enter Yes/No");
                }
            }
        } while (!exit);
    }
//endregion
}
