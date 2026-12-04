package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// This class handles the empanada type and the exact fillings they want.
public class EmpanadaMenu {
    //region ---EMPANADA MENU---
    // Display the empanada type menu
    public static String promptType(Scanner myScanner) {
        String empanadaType = null; // This empty variable is to catch set variable.
        String empanadaTypeMenu = """
                
                ---------------------
                |     EMPANADAS     |
                ---------------------
                |o 1) White flour   |
                |o 2) Corn          |
                |o 3) Yuca          |
                |o 4) Sweet Plantain|
                |o 0) Order Screen  |
                ---------------------
                """;

        do {
            // Prints the empanada menu
            System.out.print(empanadaTypeMenu);

            // Ask the user to enter the type of empanada they would like to order.
            System.out.print("Enter an empanada type: ");
            String empanadaTypeInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty input.
            if (empanadaTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (empanadaTypeInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // The rest of the cases will handle what kind of dough they want
                case "1", "one", "white", "flour", "white flour" -> empanadaType = "White flour";
                case "2", "two", "corn" -> empanadaType = "Corn";
                case "3", "three", "yuca" -> empanadaType = "Yuca";
                case "4", "four", "sweet plantain", "sweet", "plantain" -> empanadaType = "Sweet plantain";
                default ->
                    // This will handle any edge cases.
                        System.out.print("Invalid input, please enter White flour, Corn, Yuca, Sweet Plantain, Back, or 0-4.\n");
            }
        } while (empanadaType == null);

        return empanadaType;
    }

    //region ---PROTEIN MENU---
    public static String addProtein(Scanner myScanner) {
        String meat = null; // This empty variable is to catch set variable.
        String meatMenu = """
                
                --------------------
                |     Protein      |
                --------------------
                |o 1) Beef         |
                |o 2) Chicken      |
                |o 3) Pork         |
                |o 4) Chorizo      |
                |o 5) Shrimp       |
                |o 6) Steak        |
                |o 7) Salmon       |
                |o 0) Order Screen |
                --------------------
                """;

        do {
            // Prints the protein menu.
            System.out.print(meatMenu);

            // Ask the user to enter the type of protein they would like to order.
            System.out.print("Which protein would you like: ");
            String proteinInput = myScanner.nextLine().trim().toLowerCase();

            if (proteinInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            // Handles the user input if they entered the number or the name of the item.
            switch (proteinInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // The rest of the cases will handle what kind of protein they want.
                case "1", "one", "beef" -> meat = "Beef";
                case "2", "two", "chicken" -> meat = "Chicken";
                case "3", "three", "pork" -> meat = "Pork";
                case "4", "four", "chorizo" -> meat = "Chorizo";
                case "5", "five", "shrimp" -> meat = "Shrimp";
                case "6", "six", "steak" -> meat = "Steak";
                case "7", "seven", "salmon" -> meat = "Salmon";
                // This will handle any edge cases.
                default ->
                        System.out.println("Sorry, we do not have that protein available. In the meantime, feel free to select from our variety of options.");
            }
        } while (meat == null);


        return meat;
    }
    //endregion

    //region ---CHEESE MENU---
    public static String addCheese(Scanner myScanner) {
        String cheese = null; // This empty variable is to catch set variable.
        String cheeseMenu = """
                
                --------------------
                |      CHEESE      |
                --------------------
                |o 1) Mozzarella   |
                |o 2) Cheddar      |
                |o 3) Monterey Jack|
                |o 4) White        |
                |o 5) Gouda        |
                |o 6) Provolone    |
                |o 7) Colby Jack   |
                |o 0) Order Screen |
                --------------------
                """;

        do {
            // Prints the cheese menu
            System.out.print(cheeseMenu);

            // Ask the user to enter the type of cheese they would like to order.
            System.out.print("Which cheese would you like: ");
            String cheeseInput = myScanner.nextLine().trim().toLowerCase();

            if (cheeseInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (cheeseInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // The rest of the cases will handle what kind of cheese they want.
                case "1", "one", "mozzarella" -> cheese = "Mozzarella";
                case "2", "two", "cheddar" -> cheese = "Cheddar";
                case "3", "three", "monterey jack", "montarey", "jack" -> cheese = "Monterey Jack";
                case "4", "four", "white" -> cheese = "White";
                case "5", "five", "gouda" -> cheese = "Gouda";
                case "6", "six", "provolone" -> cheese = "Provolone";
                case "7", "seven", "colby jack", "colby" -> cheese = "Colby Jack";
                // This will handle any edge cases.
                default ->
                        System.out.println("Sorry, we do not have that cheese available. In the meantime, feel free to select from our variety of options.");
            }
        } while (cheese == null);

        return cheese;
    }
    //endregion

    //region ---VEGGIE MENU---
    public static String addVeggies(Scanner myScanner) {
        String veggies = null; // This empty variable is to catch set variable.
        String veggieMenu = """
                
                --------------------
                |   Vegetables     |
                --------------------
                |o 1) Spinach      |
                |o 2) Bell pepper  |
                |o 3) Cilantro     |
                |o 4) Corn         |
                |o 5) Onions       |
                |o 6) Black Beans  |
                |o 7) Jalapeños    |
                |o 0) Order Screen |
                --------------------
                """;

        do {
            // Prints the veggie menu
            System.out.print(veggieMenu);

            // Ask the user to enter the type of veggie they would like to order.
            System.out.print("Which veggie would you like: ");
            String veggieInput = myScanner.nextLine().trim().toLowerCase();

            if (veggieInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (veggieInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // The rest of the cases will handle what kind of veggies they want.
                case "1", "one", "spinach" -> veggies = "Spinach";
                case "2", "two", "bell pepper" -> veggies = "Bell pepper";
                case "3", "three", "cilantro" -> veggies = "Cilantro";
                case "4", "four", "corn" -> veggies = "Corn";
                case "5", "five", "onions" -> veggies = "Onions";
                case "6", "six", "black beans" -> veggies = "Black Beans";
                case "7", "seven", "jalapeños", "jalapenos" -> veggies = "Jalapeños";
                // This will handle any edge cases.
                default -> System.out.println("Sorry, we do not have that vegetable available.");
            }
        } while (veggies == null);

        return veggies;
    }
    //endregion

    public static String addCondiment(Scanner myScanner) {
        String condiment = null; // This empty variable is to catch set variable.
        String condimentMenu = """
                
                ----------------------
                |    CONDIMENT       |
                ----------------------
                |o 0) No condiment   |
                |o 1) Ketchup        |
                |o 2) Mayonnaise     |
                |o 3) Pink Sauce     |
                |o 4) Garlic cilantro|
                |o 5) Pico de gallo  |
                |o 6) Hot sauce      |
                |o 7) Avocado sauce  |
                ----------------------
                """;

        do {
            // Prints the condiment menu
            System.out.print(condimentMenu);
            System.out.print("Which condiment would you like: ");
            String condimentInput = myScanner.nextLine().trim().toLowerCase();

            if (condimentInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (condimentInput) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // The rest of the cases will handle what kind of condiments they want.
                case "1", "one", "ketchup" -> condiment = "Ketchup";
                case "2", "two", "mayo", "mayonnaise" -> condiment = "Mayonnaise";
                case "3", "three", "pink", "pink sauce" -> condiment = "Pink sauce";
                case "4", "four", "garlic", "cilantro", "garlic cilantro" -> condiment = "Garlic Cilantro";
                case "5", "five", "pico de gallo", "pico", "gallo" -> condiment = "Pico de gallo";
                case "6", "six", "black beans" -> condiment = "Black Beans";
                case "7", "seven", "jalapeños", "jalapenos" -> condiment = "Jalapeños";
                default -> System.out.println("Sorry, we do not have that condiment available.");
            }
        } while (condiment == null);

        return condiment;
    }

    // This method limits the filling a user can put on an empanada.
    private static int getMaxFilling(String size, boolean isDave) {
        if (isDave){
            return 42;
        }

        return switch (size) {
            case "Small" -> 2;
            case "Medium" -> 5;
            case "Large" -> 7;
            default -> 0;
        };
    }

    // handles the infinite extra items in the list.
    private static void addExtra(Scanner myScanner, List<String> fillings, int maxFilling, String size, String item) {
        boolean decided = false; // This is a boolean to handle do while below.

        // check if the size of the list is greater than OR equal to max filling or if the item is null.
        if (fillings.size() >= maxFilling || item == null) {
            return;
        }

        // This is a string add the word EXTRA behind the item.
        String extra = "Extra " + item;
        // Checks if the list contains EXTRA of that item OR if item is already in the list. if it does than it sends them to the next appropriate line.
        if (fillings.contains(extra) || fillings.contains(item)) {
            // Checks if the filling list contain extra of the item selected.
            if (!fillings.contains(extra))
            {
                do {
                    // if it doesn't it will ask the user if they would like extra.
                    System.out.print("Do you want extra " + item + "? (This reduces remaining filling space by 1) (yes/no): ");
                    String answer = myScanner.nextLine().trim().toLowerCase();

                    // if the user enters yes
                    if (answer.equals("yes"))
                    {
                        // If the filling size plus the extra space (because it needs it to add the extra) is less than the max size then it will add the extra.
                        if (fillings.size() + 1 < maxFilling) {
                            fillings.add("Extra " + item);
                            System.out.println("Added Extra " + item + "!");
                            decided = true; // This is what breaks the loop.
                        } else {
                            // Else you have reached your limit and this is what it will print.
                            System.out.println("How much " + extra + " do you need. I will add the most " + item + " that I can, trust me!");
                            return;
                        }
                    } else if (answer.equals("no"))
                    {
                        // if the user enters no, the loop will end.
                        decided = true;
                    } else
                    {
                        // This handles any other input that is not yes or no.
                        System.out.println("Please enter yes or no.");
                    }

                } while (!(decided));

            } else {
                System.out.println("You have reached your limit. I will add as much " + item + " as I can, trust me!");
            }
        } else {
            // else if the item is not there than it just adds it to the list.
            fillings.add(item);
            System.out.println("\nAdded " + item + "!");

            do {
                // Ask the user if they would like to add extra of said item.
                System.out.print("Do you want extra " + item + "? (This reduces remaining filling space by 1) (yes/no): ");
                String answer = myScanner.nextLine().trim().toLowerCase();

                if (answer.equals("yes")) {
                    if (fillings.size() + 1 < maxFilling) {
                        fillings.add("Extra " + item);
                        System.out.println("Added Extra " + item + "!");
                        decided = true;
                    }else {
                        // Else you have reached your limit and this is what it will print.
                        System.out.println("How much " + extra + " do you need. I will add the most " + item + " that I can, trust me!");
                        return;
                    }
                } else if (answer.equals("no")) {
                    decided = true;
                } else {
                    System.out.println("Please enter yes or no.");
                }

            } while (!(decided));
        }
    }

    // This method is to fill the empanada with the items that are available.
    public static List<String> promptFilling(Scanner myScanner, String size, boolean isDave) {
        List<String> fillings = new ArrayList<>(); // this is the list that I will fill and return.
        int maxFilling = getMaxFilling(size, isDave); // this is the max size that I set for the empanada base on the size.
        boolean done = false;

        String categoryMenu = """
                
                --------------------
                |   FILLING BAR    |
                --------------------
                |o 0) Order Screen |
                |o 1) Protein      |
                |o 2) Cheese       |
                |o 3) Vegetables   |
                |o 4) Done         |
                --------------------
                
                """;

        // This while loop will run until the user decides they have had enough or until
        while ((!done) && (fillings.size() < maxFilling)) {
            String picked;

            // // Prints the category menu.
            System.out.print(categoryMenu);
            // This display the ration of how much you have and how much can the empanada take.
            System.out.println("Current filling: (" + fillings.size() + "/" + maxFilling + "): " + fillings);
            // Ask the user which sub-menu would they like to go into.
            System.out.print("What would you like to add: ");
            String choice = myScanner.nextLine().trim().toLowerCase();

            if (choice.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            switch (choice) {
                // This will bring you back to the main menu.
                case "0", "zero", "order", "order screen" -> {
                    return null;
                }
                // The rest of the cases will handle what category they want to go into.
                case "1", "one", "protein", "meat" -> {
                    picked = addProtein(myScanner);
                    addExtra(myScanner, fillings, maxFilling, size, picked);
                }
                case "2", "two", "cheese" -> {
                    picked = addCheese(myScanner);
                    addExtra(myScanner, fillings, maxFilling, size, picked);
                }
                case "3", "three", "vegetables", "veggies", "vegetable" -> {
                    picked = addVeggies(myScanner);
                    addExtra(myScanner, fillings, maxFilling, size, picked);
                }
                // if the user wants a yaniqueque
                case "4", "four", "done" -> done = true;

                default -> {
                    System.out.println("Invalid Input, please enter Protein, Cheese, Vegetables, Done, Back, or 0-4.");
                }
            }
        }

        if (!done && fillings.size() == 42){
            System.out.println("Great job Dave! YOu have loaded this empanada with all the fillings and extra fillings I have. Now Im bankrupt!");
        }

        // If the empanada reaches maximum capacity it will get this message
        if (!done && fillings.size() == maxFilling) {
            System.out.println("Max of " + maxFilling + " items reached for a " + size + " empanada.");
        }

        return fillings;
    }

}