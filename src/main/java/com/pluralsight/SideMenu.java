package com.pluralsight;

import java.util.Scanner;

public class SideMenu {
    //region ---SIDE MENU---
    public static String promptType(Scanner myScanner) {
        String sideType = null;
        String sideTypeMenu = """
                
                --------------------
                |       SIDE       |
                --------------------
                |o 0) Back         |
                |o 1) Salad        |
                |o 2) Hot sides    |
                |o 3) Chips        |
                --------------------
                
                """;

        System.out.print(sideTypeMenu);

        do {
            System.out.print("Enter a side type: ");
            String sideTypeInput = myScanner.nextLine().trim().toLowerCase();

            if (sideTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (sideTypeInput.equals("0") || sideTypeInput.equals("back")) {
                return null;
            }

            switch (sideTypeInput) {
                case "1", "one", "salad" -> sideType = "Salad";
                case "2", "two", "hot", "hot side", "hot sides" -> sideType = "Hot side";
                case "3", "three", "chips" -> sideType = "Chips";
                default -> System.out.print("Invalid Input, please enter Salad, Hot sides, Chips, Back, or 0-3.\n");
            }
        } while (sideType == null);

        return sideType;
    }

    public static String promptFreeType(Scanner myScanner) {
        String sideType = null;
        String freeSideMenu = """
                
                --------------------
                |    FREE SIDE     |
                --------------------
                |o 0) Back         |
                |o 1) Salad        |
                |o 2) Hot sides    |
                --------------------
                
                """;

        System.out.print(freeSideMenu);

        do {
            System.out.print("Enter a free side type: ");
            String sideTypeInput = myScanner.nextLine().trim().toLowerCase();

            if (sideTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (sideTypeInput.equals("0") || sideTypeInput.equals("back")) {
                return null;
            }

            switch (sideTypeInput) {
                case "1", "one", "salad" -> sideType = "Salad";
                case "2", "two", "hot", "hot side", "hot sides" -> sideType = "Hot side";
                case "3", "three", "chips" ->
                        System.out.println("Sorry, chips are not free. You can order chips separately from the Side menu.");
                default -> System.out.print("Invalid Input, please enter Salad, Hot sides, Back, or 0-2.\n");
            }
        } while (sideType == null);

        return sideType;
    }
    //endregion

    //region ---SPECIFIC SIDE---
    public static String promptSide(Scanner myScanner, String type) {
        String sideChoice = null;
        String sideMenu;

        do {
            if (type.equalsIgnoreCase("salad")) {
                sideMenu = """
                        --------------------
                        |      SALAD       |
                        --------------------
                        |o 0) Back         |
                        |o 1) Potato       |
                        |o 2) Macaroni     |
                        |o 3) Pasta        |
                        |o 4) Garden       |
                        |o 5) Coleslaw     |
                        --------------------
                        
                        """;

                System.out.print(sideMenu);
                System.out.print("Which salad would you like: ");
                String sideInput = myScanner.nextLine().trim().toLowerCase();

                if (sideInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                if (sideInput.equals("0") || sideInput.equals("back")) {
                    return null;
                }

                switch (sideInput) {
                    case "1", "one", "potato" -> sideChoice = "Potato";
                    case "2", "two", "macaroni" -> sideChoice = "Macaroni";
                    case "3", "three", "pasta" -> sideChoice = "Pasta";
                    case "4", "four", "garden" -> sideChoice = "Garden";
                    case "5", "five", "coleslaw" -> sideChoice = "Coleslaw";
                    default -> System.out.println("Sorry, we do not have that salad available.");
                }
            } else if (type.equalsIgnoreCase("hot side")) {
                sideMenu = """
                         ---------------------------------
                         |           HOT SIDE            |
                         ---------------------------------
                         |o 0) Back                      |
                         |o 1) Mac and cheese            |
                         |o 2) Sweet plantain            |
                         |o 3) Tostones (fried plantain) |
                         |o 4) Fried yuca                |
                         |o 5) Corn on the cob           |
                         |o 6) French fries              |
                         ---------------------------------
                        
                        """;

                System.out.print(sideMenu);
                System.out.print("Which hot side would you like: ");
                String sideInput = myScanner.nextLine().trim().toLowerCase();

                if (sideInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                if (sideInput.equals("0") || sideInput.equals("back")) {
                    return null;
                }

                switch (sideInput) {
                    case "1", "one", "mac", "mac and cheese", "mac & cheese" -> sideChoice = "Mac and cheese";
                    case "2", "two", "sweet plantain" -> sideChoice = "Sweet plantain";
                    case "3", "three", "tostones", "fried plantain" -> sideChoice = "Tostones";
                    case "4", "four", "fried yuca", "yuca" -> sideChoice = "Fried yuca";
                    case "5", "five", "corn on the cob", "corn" -> sideChoice = "Corn on the cob";
                    case "6", "six", "french fries", "fries" -> sideChoice = "French fries";
                    default -> System.out.println("Sorry, we do not have that hot side available.");
                }
            } else if (type.equalsIgnoreCase("chips")) {
                sideMenu = """
                         ----------------------------
                         |          CHIPS           |
                         ----------------------------
                         |o 0) Back                 |
                         |o 1) Nacho cheese Doritos |
                         |o 2) Tostitos hint of lime|
                         |o 3) Flaming hot Cheetos  |
                         |o 4) Classic Lays         |
                         |o 5) Cheddar Ruffles      |
                         |o 6) Hojuelitas de BBQ    |
                         |o 7) Hojuelitas de queso  |
                         ----------------------------
                        
                        """;

                System.out.print(sideMenu);
                System.out.print("Which Chips would you like: ");
                String sideInput = myScanner.nextLine().trim().toLowerCase();

                if (sideInput.isEmpty()) {
                    System.out.print("Input cannot be empty.\n");
                    continue;
                }

                if (sideInput.equals("0") || sideInput.equals("back")) {
                    return null;
                }

                switch (sideInput) {
                    case "1", "one", "nacho cheese", "doritos" -> sideChoice = "Nacho cheese Doritos";
                    case "2", "two", "tostitos hint of lime", "tostitos" -> sideChoice = "Tostitos hint of lime";
                    case "3", "three", "flaming hot cheetos", "cheetos" -> sideChoice = "Flaming hot Cheetos";
                    case "4", "four", "classic lays", "lays" -> sideChoice = "Classic Lays";
                    case "5", "five", "cheddar ruffles", "ruffles" -> sideChoice = "Cheddar Ruffles";
                    case "6", "six", "hojuelitas de bbq", "bbq" -> sideChoice = "Hojuelitas de BBQ";
                    case "7", "seven", "hojuelitas de queso" -> sideChoice = "Hojuelitas de queso";
                    default -> System.out.println("Sorry, we do not have that chip available.");
                }
            }
        } while (sideChoice == null);

        return sideChoice;
    }
}