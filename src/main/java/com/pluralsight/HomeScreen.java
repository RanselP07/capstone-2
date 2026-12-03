package com.pluralsight;

import java.util.Scanner;


public class HomeScreen {
    //region ---Home Screen---
    // Display the home screen menu.
    public static void menu() {
        Scanner myScanner = new Scanner(System.in);
        boolean exit = false;

        do {
            // Prompt the user to answer if they would like to order or exit.
            System.out.print("Would you like to order? ");
            String userInput = myScanner.nextLine().toLowerCase();

            if (userInput.isEmpty()) {
                System.out.println("Input cannot be empty, enter Yes/No");
                continue;
            }

            // Routes valid input to start a new order or to exit the application.
            switch (userInput) {
                case "yes" -> {
                    OrderScreen.menu();
                }
                case "no" -> {
                    System.out.print("Thanks for coming! Have a great day.");
                    exit = true;
                }
                default -> {
                    System.out.println("Invalid Input, please enter Yes/No");
                }
            }
        } while (!exit);
    }
//endregion
}
