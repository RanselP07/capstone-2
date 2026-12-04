package com.pluralsight;

import java.util.Scanner;

// This class handles the drink type and the exact drink they want.
public class DrinkMenu {
    //region ---DRINKS MENU---
    // Display the drink type menu
    public static String promptType(Scanner myScanner) {
        String drinkType = null; // This empty variable is to catch set variable.
        String drinkTypeMenu = """
                
                --------------------
                |      DRINKS      |
                --------------------
                |o 0) Order Screen |
                |o 1) Soda         |
                |o 2) Juice        |
                |o 3) Water        |
                --------------------
                
                """;

        do {
            // Prints the drink menu
            System.out.print(drinkTypeMenu);

            // Ask the user to enter the type of drink they would like to order.
            System.out.print("Enter a drink type: ");
            String drinkTypeInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (drinkTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            // Handles the user input if they entered the number or the name of the item.
            switch (drinkTypeInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // This will store the type and send user to the soda menu.
                case "1", "one", "soda" -> {
                    drinkType = "Soda";
                }
                // This will store the type and send user to the juice menu.
                case "2", "two","juice" -> {
                    drinkType = "Juice";
                }
                // This will just return water.
                case "3", "three","water" -> {
                    drinkType = "Water";
                }
                default -> {
                    // Handles any other invalid edge case.
                    System.out.print("Invalid Input, please enter Soda, Juice, Water, or 1-3.\n");
                }
            }
            // This do-while loop will run until the drink type is not null.
        } while (drinkType == null);

        return drinkType;
    }
//endregion

    //region ---SPECIFIC DRINK---
    // Display each drink we have available based on the drink they chose.
    public static String promptFlavor(Scanner myScanner, String type) {
        String drinkFlavor = null; // this variable is to store the specific drink.
        String drinkFlavorMenu;

        do {
//region ---SODA MENU---
            // If the user picked soda, then the program will direct them to the soda menu.
            if (type.equalsIgnoreCase("soda")) {

                drinkFlavorMenu = """
                        --------------------
                        |      SODA        |
                        --------------------
                        |o 0) Order Screen |
                        |o 1) Coca-Cola    |
                        |o 2) Sprite       |
                        |o 3) Pepsi        |
                        |o 4) Orange Fanta |
                        |o 5) Dr. Pepper   |
                        |o 6) Mountain Dew |
                        |o 7) Ginger Ale   |
                        --------------------
                        
                        """;

                // Prints the soda menu.
                System.out.print(drinkFlavorMenu);

                // Prompts user to enter the soda they desire.
                System.out.print("Which soda would you like: ");
                String drinkFlavorInput = myScanner.nextLine().trim().toLowerCase();

                // Handles an empty input.
                if (drinkFlavorInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                // Handles the user input if he entered the number or the name of the soda.
                switch (drinkFlavorInput) {
                    // This will bring you back to the main menu.
                    case "0", "zero", "order", "order screen" -> {
                        return null;
                    }
                    // The rest of the cases will store the specific drink.
                    case "1", "one", "coca cola", "coke" -> {
                        drinkFlavor = "Coca-Cola";
                    }
                    case "2", "two", "sprite" -> {
                        drinkFlavor = "Sprite";
                    }
                    case "3", "three", "pepsi" -> {
                        drinkFlavor = "Pepsi";
                    }
                    case "4", "four", "orange fanta", "fanta", "orange" -> {
                        drinkFlavor = "Orange Fanta";
                    }
                    case "5", "five", "dr pepper", "pepper" -> {
                        drinkFlavor = "Dr. Pepper";
                    }
                    case "6", "six", "mountain dew", "mountain", "dew" -> {
                        drinkFlavor = "Mountain Dew";
                    }
                    case "7", "seven", "ginger ale", "ginger", "ale" -> {
                        drinkFlavor = "Ginger Ale";
                    }
                    default -> {
                        // Handles any invalid  other edge case.
                        System.out.println("Sorry, we do not have that soda available.");
                    }

                }
            }
//endregion

//region ---JUICE MENU---
            // If the user picked juice, then the program will direct them to the juice menu.
            if (type.equalsIgnoreCase("juice")) {

                drinkFlavorMenu = """
                        ------------------------------------------
                        |                 JUICE                  |
                        ------------------------------------------
                        |o 0) Order Screen                       |
                        |o 1) Orange and milk (Morir soñando)    |
                        |o 2) Passion fruit (Chinola)            |
                        |o 3) Tamarind (Tamarindo)               |
                        |o 4) Mango                              |
                        |o 5) Lemonade (limonada)                |
                        |o 6) Pineapple                          |
                        |o 7) Cherry (Cereza)                    |
                        ------------------------------------------
                        
                        """;

                // Prints the juice menu.
                System.out.print(drinkFlavorMenu);

                // Prompts the user to enter the juice they desire.
                System.out.print("Which Juice would you like: ");
                String drinkFlavorInput = myScanner.nextLine().trim().toLowerCase();

                // Handles an empty case
                if (drinkFlavorInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                // Handles the user input if he entered the number or the name of the juice.
                switch (drinkFlavorInput) {
                    // This will bring you back to the main menu.
                    case "0", "zero", "order", "order screen" -> {
                        return null;
                    }
                    // The rest of the cases will store the specific drink.
                    case "1", "one", "morir sonando", "morir soñando", "orange and milk" -> {
                        drinkFlavor = "Orange and milk (Morir soñando)";
                    }
                    case "2", "two", "passion fruit", "chinola" -> {
                        drinkFlavor = "Passion fruit (Chinola)";
                    }
                    case "3", "three", "tamarindo", "tamarind" -> {
                        drinkFlavor = "Tamarind (Tamarindo)";
                    }
                    case "4", "four", "mango" -> {
                        drinkFlavor = "Mango";
                    }
                    case "5", "five", "limon", "limonada", "lemonade" -> {
                        drinkFlavor = "Lemonade (limonada)";
                    }
                    case "6", "six", "piña", "pineapple" -> {
                        drinkFlavor = "Pineapple";
                    }
                    case "7", "seven", "cherry", "cereza" -> {
                        drinkFlavor = "Cherry (Cereza)";
                    }
                    default -> {
                        // Handles any invalid  other edge case.
                        System.out.println("Sorry, we do not have that juice available.");
                    }
                }

            }
//endregion

//region ---WATER---
            // If the user picked water, then the program will return water.
            if (type.equalsIgnoreCase("water")) {
                drinkFlavor = "Water";
            }
//endregion
            // This do-while loop will run until it returns a valid drink from the user.
        } while (drinkFlavor == null);

        return drinkFlavor;
    }
//endregion
}
