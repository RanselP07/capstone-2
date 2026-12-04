package com.pluralsight;

import java.util.Scanner;

// This class handles the side type and the exact drink they want.
public class SideMenu {
    //region ---SIDE MENU---
    public static String promptType(Scanner myScanner) {
        String sideType = null; // This empty variable is to catch set variable.
        String sideTypeMenu = """
                
                --------------------
                |       SIDE       |
                --------------------
                |o 0) Order Screen |
                |o 1) Salad        |
                |o 2) Hot sides    |
                |o 3) Chips        |
                --------------------
                
                """;


        do {
            // Prints the side menu
            System.out.print(sideTypeMenu);

            // Ask the user to enter the type of drink they would like to order.
            System.out.print("Enter a side type: ");
            String sideTypeInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (sideTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (sideTypeInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // This will store the type and send user to the salad menu.
                case "1", "one", "salad" -> sideType = "Salad";
                // This will store the type and send user to the hot side menu.
                case "2", "two", "hot", "hot side", "hot sides" -> sideType = "Hot side";
                // This will store the type and send user to the chips menu.
                case "3", "three", "chips" -> sideType = "Chips";
                // Handles any other invalid edge case.
                default -> System.out.print("Invalid Input, please enter Salad, Hot sides, Chips, Back, or 0-3.\n");
            }
        } while (sideType == null);

        return sideType;
    }

    // Display the FREE side type menu
    public static String promptFreeType(Scanner myScanner) {
        String sideType = null;
        String freeSideMenu = """
                
                --------------------
                |    FREE SIDE     |
                --------------------
                |o 0) Order Screen |
                |o 1) Salad        |
                |o 2) Hot sides    |
                --------------------
                
                """;

        do {
            // Prints the free side menu
            System.out.print(freeSideMenu);

            // Ask the user to enter the type of free side they would like to order.
            System.out.print("Enter a free side type: ");
            String sideTypeInput = myScanner.nextLine().trim().toLowerCase();

            if (sideTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (sideTypeInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // This will store the type and send user to the salad menu.
                case "1", "one", "salad" -> sideType = "Salad";
                // This will store the type and send user to the hot side menu.
                case "2", "two", "hot", "hot side", "hot sides" -> sideType = "Hot side";
                // This will store the type and send user to the chips menu.
                case "3", "three", "chips" ->
                        System.out.println("Sorry, chips are not free. You can order chips separately from the Side menu.");
                // Handles any other invalid edge case.
                default -> System.out.print("Invalid Input, please enter Salad, Hot sides, Back, or 0-2.\n");
            }
        } while (sideType == null);

        return sideType;
    }
    //endregion

    //region ---SPECIFIC SIDE---
    // Display each side we have available based on the side they chose.
    public static String promptSide(Scanner myScanner, String type) {
        String sideChoice = null;
        String sideMenu;

        do {
            //region ---SALAD MENU---
            // If the user picked soda, then the program will direct them to the soda menu.
            if (type.equalsIgnoreCase("salad")) {
                sideMenu = """
                        --------------------
                        |      SALAD       |
                        --------------------
                        |o 0) Order Screen |
                        |o 1) Potato       |
                        |o 2) Macaroni     |
                        |o 3) Pasta        |
                        |o 4) Garden       |
                        |o 5) Coleslaw     |
                        --------------------
                        
                        """;

                // Prints the soda menu.
                System.out.print(sideMenu);

                // Prompts user to enter the salad they desire.
                System.out.print("Which salad would you like: ");
                String sideInput = myScanner.nextLine().trim().toLowerCase();

                if (sideInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                switch (sideInput) {
                    // This will bring you back to the main menu.
                    case "0", "zero", "order", "order screen" -> {
                        return null;
                    }
                    // The rest of the cases will store the specific side.
                    case "1", "one", "potato" -> sideChoice = "Potato";
                    case "2", "two", "macaroni" -> sideChoice = "Macaroni";
                    case "3", "three", "pasta" -> sideChoice = "Pasta";
                    case "4", "four", "garden" -> sideChoice = "Garden";
                    case "5", "five", "coleslaw" -> sideChoice = "Coleslaw";
                    default -> System.out.println("Sorry, we do not have that salad available.");
                }
            }
            //endregion

            //region ---HOT SIDE MENU---
            if (type.equalsIgnoreCase("hot side")) {
                sideMenu = """
                         ---------------------------------
                         |           HOT SIDE            |
                         ---------------------------------
                         |o 0) Order Screen              |
                         |o 1) Mac and cheese            |
                         |o 2) Sweet plantain            |
                         |o 3) Tostones (fried plantain) |
                         |o 4) Fried yuca                |
                         |o 5) Corn on the cob           |
                         |o 6) French fries              |
                         ---------------------------------
                        
                        """;

                // Prints the hot side menu.
                System.out.print(sideMenu);

                // Prompts user to enter the side they desire.
                System.out.print("Which hot side would you like: ");
                String sideInput = myScanner.nextLine().trim().toLowerCase();

                if (sideInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                switch (sideInput) {
                    // This will bring you back to the main menu.
                    case "0", "zero", "order", "order screen" -> {
                        return null;
                    }
                    // The rest of the cases will store the specific side.
                    case "1", "one", "mac", "mac and cheese", "mac & cheese" -> sideChoice = "Mac and cheese";
                    case "2", "two", "sweet plantain" -> sideChoice = "Sweet plantain";
                    case "3", "three", "tostones", "fried plantain" -> sideChoice = "Tostones";
                    case "4", "four", "fried yuca", "yuca" -> sideChoice = "Fried yuca";
                    case "5", "five", "corn on the cob", "corn" -> sideChoice = "Corn on the cob";
                    case "6", "six", "french fries", "fries" -> sideChoice = "French fries";
                    default -> System.out.println("Sorry, we do not have that hot side available.");
                }
            }
            //endregion

            //region ---CHIPS MENU---
            if (type.equalsIgnoreCase("chips")) {
                sideMenu = """
                         ----------------------------
                         |          CHIPS           |
                         ----------------------------
                         |o 0) Order Screen         |
                         |o 1) Nacho cheese Doritos |
                         |o 2) Tostitos hint of lime|
                         |o 3) Flaming hot Cheetos  |
                         |o 4) Classic Lays         |
                         |o 5) Cheddar Ruffles      |
                         |o 6) Hojuelitas de BBQ    |
                         |o 7) Hojuelitas de queso  |
                         ----------------------------
                        
                        """;

                // Prints the chips menu.
                System.out.print(sideMenu);

                // Prompts user to enter the chips they desire.
                System.out.print("Which Chips would you like: ");
                String sideInput = myScanner.nextLine().trim().toLowerCase();

                if (sideInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                switch (sideInput) {
                    // This will bring you back to the main menu.
                    case "0", "zero", "order", "order screen" -> {
                        return null;
                    }
                    // The rest of the cases will store the specific side.
                    case "1", "one", "nacho cheese", "doritos" -> sideChoice = "Nacho cheese Doritos";
                    case "2", "two", "tostitos hint of lime", "tostitos" -> sideChoice = "Tostitos hint of lime";
                    case "3", "three", "flaming hot cheetos", "cheetos" -> sideChoice = "Flaming hot Cheetos";
                    case "4", "four", "classic lays", "lays" -> sideChoice = "Classic Lays";
                    case "5", "five", "cheddar ruffles", "ruffles" -> sideChoice = "Cheddar Ruffles";
                    case "6", "six", "hojuelitas de bbq", "bbq" -> sideChoice = "Hojuelitas de BBQ";
                    case "7", "seven", "hojuelitas de queso" -> sideChoice = "Hojuelitas de queso";
                    default -> System.out.println("Sorry, we do not have that chip available.");
                }
                //endregion
            }
        } while (sideChoice == null);

        return sideChoice;
    }
}