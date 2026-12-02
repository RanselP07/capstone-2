package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmpanadaMenu {
    public static String promptType(Scanner myScanner) {
        String empanadaType = null; // This empty variable is to catch set variable.
        String empanadaTypeMenu = """
                
                ---------------------
                |     EMPANADAS     |
                ---------------------
                |o 1) Wheat         |
                |o 2) Corn          |
                |o 3) Yuca          |
                |o 4) Sweet Plantain|
                ---------------------
                
                """;

        System.out.print(empanadaTypeMenu);

        do {
            System.out.print("Enter a empanada type: ");
            String empanadaTypeInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (empanadaTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (empanadaTypeInput) {
                case "1", "one", "wheat" -> {
                    empanadaType = "Wheat";
                }
                case "2", "two", "corn" -> {
                    empanadaType = "Corn";
                }
                case "3", "three", "yuca" -> {
                    empanadaType = "Yuca";
                }
                case "4", "four", "sweet plantain", "sweet", "plantain" -> {
                    empanadaType = "Sweet plantain";
                }
                default -> {
                    System.out.print("Invalid input, please enter Wheat, Corn, Yuca, Sweet Plantain ot 1-4.\n");
                }
            }

        } while (empanadaType == null);

        return empanadaType;
    }

    //region ---PROTEIN MENU---
    public static String addProtein(Scanner myScanner) {
        boolean back = false;
        String meat = null;
        String meatMenu;

        do {
            // If the user picked soda, then the program will direct them to the soda menu.

            meatMenu = """
                    --------------------
                    |     Protein      |
                    --------------------
                    |o 0) Back         |
                    |o 1) Beef         |
                    |o 2) Chicken      |
                    |o 3) Pork         |
                    |o 4) Chorizo      |
                    |o 5) Shrimp       |
                    |o 6) Steak        |
                    |o 7) Salmon       |
                    --------------------
                    
                    """;

            // Prints the soda menu.
            System.out.print(meatMenu);

            // Prompts user to enter the soda they desire.
            System.out.print("Which protein would you like: ");
            String proteinInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (proteinInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            // Handles the user input if he entered the number or the name of the soda.
            switch (proteinInput) {
                case "0", "done" -> {
                    back = true;
                }
                case "1", "one", "beef" -> {
                    meat = "Beef";
                    back = true;
                }
                case "2", "two", "chicken" -> {
                    meat = "Chicken";
                    back = true;
                }
                case "3", "three", "pork" -> {
                    meat = "Pork";
                    back = true;
                }
                case "4", "four", "chorizo" -> {
                    meat = "Chorizo";
                    back = true;
                }
                case "5", "five", "shrimp" -> {
                    meat = "Shrimp";
                    back = true;
                }
                case "6", "six", "steak" -> {
                    meat = "Steak";
                    back = true;
                }
                case "7", "seven", "salmon" -> {
                    meat = "Salmon";
                    back = true;
                }
                default -> {
                    // Handles any invalid  other edge case.
                    System.out.println("Sorry, we do not have that protein available.");
                }

            }

        } while (!back);

        return meat;
    }
    //endregion

    //region ---CHEESE MENU---
    public static String addCheese(Scanner myScanner) {
        boolean back = false;
        String cheese = null;
        String cheeseMenu;

        do {
            // If the user picked soda, then the program will direct them to the soda menu.

            cheeseMenu = """
                    --------------------
                    |      CHEESE      |
                    --------------------
                    |o 0) Back         |
                    |o 1) Mozzarella   |
                    |o 2) Cheddar      |
                    |o 3) Monterey Jack|
                    |o 4) White        |
                    |o 5) Gouda        |
                    |o 6) Provolone    |
                    |o 7) Colby Jack   |
                    --------------------
                    
                    """;

            // Prints the soda menu.
            System.out.print(cheeseMenu);

            // Prompts user to enter the soda they desire.
            System.out.print("Which cheese would you like: ");
            String proteinInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (proteinInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            // Handles the user input if he entered the number or the name of the soda.
            switch (proteinInput) {
                case "0", "done" -> {
                    back = true;
                }
                case "1", "one", "mozzarella" -> {
                    cheese = "Mozzarella";
                    back = true;
                }
                case "2", "two", "cheddar" -> {
                    cheese = "Cheddar";
                    back = true;
                }
                case "3", "three", "monterey jack", "montarey", "jack" -> {
                    cheese = "Monterey Jack";
                    back = true;
                }
                case "4", "four", "white" -> {
                    cheese = "White";
                    back = true;
                }
                case "5", "five", "gouda" -> {
                    cheese = "Gouda";
                    back = true;
                }
                case "6", "six", "provolone" -> {
                    cheese = "Provolone";
                    back = true;
                }
                case "7", "seven", "colby jack", "colby" -> {
                    cheese = "Colby Jack";
                    back = true;
                }
                default -> {
                    // Handles any invalid  other edge case.
                    System.out.println("Sorry, we do not have that cheese available.");
                }

            }
        } while (!back);

        return cheese;
    }
    //endregion

    //region ---VEGGIE MENU---
    public static String addVeggies(Scanner myScanner) {
        boolean back = false;
        String veggies = null;
        String veggieMenu;

        do {
            // If the user picked soda, then the program will direct them to the soda menu.

            veggieMenu = """
                    --------------------
                    |   Vegetables     |
                    --------------------
                    |o 0) Back         |
                    |o 1) Spinach      |
                    |o 2) Bell pepper  |
                    |o 3) Cilantro     |
                    |o 4) Corn         |
                    |o 5) Onions       |
                    |o 6) Black Beans  |
                    |o 7) Jalapeños    |
                    --------------------
                    
                    """;

            // Prints the soda menu.
            System.out.print(veggieMenu);

            // Prompts user to enter the soda they desire.
            System.out.print("Which veggie would you like: ");
            String proteinInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (proteinInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            // Handles the user input if he entered the number or the name of the soda.
            switch (proteinInput) {
                case "0", "done" -> {
                    back = true;
                }
                case "1", "one", "spinach" -> {
                    veggies = "Spinach";
                    back = true;
                }
                case "2", "two", "bell pepper" -> {
                    veggies = "Bell pepper";
                    back = true;
                }
                case "3", "three", "cilantro" -> {
                    veggies = "Cilantro";
                    back = true;
                }
                case "4", "four", "corn" -> {
                    veggies = "Corn";
                    back = true;
                }
                case "5", "five", "onions" -> {
                    veggies = "Onions";
                    back = true;
                }
                case "6", "six", "black beans" -> {
                    veggies = "Black Beans";
                    back = true;
                }
                case "7", "seven", "jalapeños", "jalapenos" -> {
                    veggies = "Jalapeños";
                    back = true;
                }
                default -> {
                    // Handles any invalid  other edge case.
                    System.out.println("Sorry, we do not have that vegetable available.");
                }

            }
        } while (!back);

        return veggies;
    }
    //endregion

    private static int getMaxFilling(String size) {
        return switch (size) {
            case "Small" -> 2;
            case "Medium" -> 5;
            case "Large" -> 7;
            default -> 0;
        };
    }

    public static List<String> promptFilling(Scanner myScanner, String size) {
        List<String> fillings = new ArrayList<>();
        int maxFilling = getMaxFilling(size);
        boolean done = false;

        String categoryMenu = """
                --------------------
                |   FILLING BAR    |
                --------------------
                |o 0) Done         |
                |o 1) Protein      |
                |o 2) Cheese       |
                |o 3) Vegetables   |
                --------------------
                
                """;

        while ((!done) && (fillings.size() < maxFilling)) {
            String picked = null;

            System.out.print(categoryMenu);
            System.out.println("Current filling: (" + fillings.size() + "/" + maxFilling + "): " + fillings);
            System.out.print("What would you like to add: ");
            String choice = myScanner.nextLine().trim().toLowerCase();

            if (choice.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

             switch (choice) {
                case "0", "done" -> {
                    done = true;
                }
                case "1", "one", "protein", "meat" -> {
                    picked = addProtein(myScanner);
                }
                case "2", "two", "cheese" -> {
                    picked = addCheese(myScanner);
                }
                case "3", "three", "vegetables", "veggies", "vegetable" -> {
                    picked = addVeggies(myScanner);
                }
                default -> {
                    System.out.println("Invalid Input, please enter Protein, Cheese, Vegetables, or 0-3.");
                }
            };

            if (picked != null) {
                fillings.add(picked);
                System.out.println("Added " + picked + "!");
            }
        }

        if (fillings.size() == maxFilling) {
            System.out.println("Max of " + maxFilling + " items reached for a " + size + " empanada.");
        }

        return fillings;
    }

}