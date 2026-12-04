package com.pluralsight;

import java.util.Scanner;

// This class handles the user input for quantity and size.
public class ItemPrompt {
    //region ---QUANTITY---
    public static int quantity(Scanner myScanner) {
        int quantity = 0;

        do {
            // Prompt the user to answer how many of this item they would like.
            System.out.print("\nEnter the quantity: ");
            String quantityString = myScanner.nextLine().trim().toLowerCase();

            // This is a try-catch for the program to handle invalid integer inputs.
            try {
                // If the input is empty.
                if (quantityString.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                }

                // If input is valid then it will parse the string to an integer.
                quantity = Integer.parseInt(quantityString);

                // Check if the number is greater than 0.
                if (quantity < 0){
                    System.out.print("Input a number bigger than 0.\n");
                }

            } catch (NumberFormatException e) {
                // Handles any other input that is NOT a valid integer.
                System.out.print("Invalid Input, please enter a number greater than 0.\n");
            }
            // The program will exit the loop once the user input a number bigger than 0.
        } while (!(quantity > 0));

        return quantity;
    }
    //endregion

    //region---SIZE---
    public static String size(Scanner myScanner) {
        String size = null; // Empty variable (for now) to store the size the user wants.

        String sizeScreen = """
                
                --------------------
                |       SIZE       |
                --------------------
                |o 1) Small        |
                |o 2) Medium       |
                |o 3) Large        |
                |o 0) Order Screen |
                --------------------
                """;

        do {
            System.out.print(sizeScreen);

            // Prompt the user to answer the size of the item.
            System.out.print("Enter the size: ");
            String userInput = myScanner.nextLine().trim().toLowerCase();

            // if the input is empty.
            if (userInput.isEmpty()) {
                System.out.print("Input cannot be empty, please enter Small, Medium, Large, or 1-3.\n");
                continue;
            }

            if (userInput.equals("0") || userInput.equals("back")) {
                return null;
            }

            // Handles the user input if he entered the number or the name of the item.
            switch (userInput) {
                case "1", "one", "small" -> size = "Small";
                case "2", "two", "medium" -> size = "Medium";
                case "3", "three", "large" -> size = "Large";
                default -> {
                    System.out.println("Invalid size, please enter Small, Medium, Large, or 1-3.");
                }
            }

        } while (size == null);

        return size;
    }
    //endregion
}
