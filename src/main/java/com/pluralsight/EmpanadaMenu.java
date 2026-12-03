package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmpanadaMenu {
    public static String promptType(Scanner myScanner) {
        String empanadaType = null;
        String empanadaTypeMenu = """
                
                ---------------------
                |     EMPANADAS     |
                ---------------------
                |o 0) Back          |
                |o 1) Wheat         |
                |o 2) Corn          |
                |o 3) Yuca          |
                |o 4) Sweet Plantain|
                ---------------------
                
                """;

        System.out.print(empanadaTypeMenu);

        do {
            System.out.print("Enter an empanada type: ");
            String empanadaTypeInput = myScanner.nextLine().trim().toLowerCase();

            if (empanadaTypeInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (empanadaTypeInput.equals("0") || empanadaTypeInput.equals("back")) {
                return null;
            }

            switch (empanadaTypeInput) {
                case "1", "one", "wheat" -> empanadaType = "Wheat";
                case "2", "two", "corn" -> empanadaType = "Corn";
                case "3", "three", "yuca" -> empanadaType = "Yuca";
                case "4", "four", "sweet plantain", "sweet", "plantain" -> empanadaType = "Sweet plantain";
                default ->
                        System.out.print("Invalid input, please enter Wheat, Corn, Yuca, Sweet Plantain, Back, or 0-4.\n");
            }
        } while (empanadaType == null);

        return empanadaType;
    }

    //region ---PROTEIN MENU---
    public static String addProtein(Scanner myScanner) {
        String meat = null;
        String meatMenu = """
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

        do {
            System.out.print(meatMenu);
            System.out.print("Which protein would you like: ");
            String proteinInput = myScanner.nextLine().trim().toLowerCase();

            if (proteinInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (proteinInput.equals("0") || proteinInput.equals("back")) {
                return null;
            }

            switch (proteinInput) {
                case "1", "one", "beef" -> meat = "Beef";
                case "2", "two", "chicken" -> meat = "Chicken";
                case "3", "three", "pork" -> meat = "Pork";
                case "4", "four", "chorizo" -> meat = "Chorizo";
                case "5", "five", "shrimp" -> meat = "Shrimp";
                case "6", "six", "steak" -> meat = "Steak";
                case "7", "seven", "salmon" -> meat = "Salmon";
                default -> System.out.println("Sorry, we do not have that protein available.");
            }
        } while (meat == null);


        return meat;
    }
    //endregion

    //region ---CHEESE MENU---
    public static String addCheese(Scanner myScanner) {
        String cheese = null;
        String cheeseMenu = """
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

        do {
            System.out.print(cheeseMenu);
            System.out.print("Which cheese would you like: ");
            String cheeseInput = myScanner.nextLine().trim().toLowerCase();

            if (cheeseInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (cheeseInput.equals("0") || cheeseInput.equals("back")) {
                return null;
            }

            switch (cheeseInput) {
                case "1", "one", "mozzarella" -> cheese = "Mozzarella";
                case "2", "two", "cheddar" -> cheese = "Cheddar";
                case "3", "three", "monterey jack", "montarey", "jack" -> cheese = "Monterey Jack";
                case "4", "four", "white" -> cheese = "White";
                case "5", "five", "gouda" -> cheese = "Gouda";
                case "6", "six", "provolone" -> cheese = "Provolone";
                case "7", "seven", "colby jack", "colby" -> cheese = "Colby Jack";
                default -> System.out.println("Sorry, we do not have that cheese available.");
            }
        } while (cheese == null);

        return cheese;
    }
    //endregion

    //region ---VEGGIE MENU---
    public static String addVeggies(Scanner myScanner) {
        String veggies = null;
        String veggieMenu = """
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

        do {
            System.out.print(veggieMenu);
            System.out.print("Which veggie would you like: ");
            String veggieInput = myScanner.nextLine().trim().toLowerCase();

            if (veggieInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (veggieInput.equals("0") || veggieInput.equals("back")) {
                return null;
            }

            switch (veggieInput) {
                case "1", "one", "spinach" -> veggies = "Spinach";
                case "2", "two", "bell pepper" -> veggies = "Bell pepper";
                case "3", "three", "cilantro" -> veggies = "Cilantro";
                case "4", "four", "corn" -> veggies = "Corn";
                case "5", "five", "onions" -> veggies = "Onions";
                case "6", "six", "black beans" -> veggies = "Black Beans";
                case "7", "seven", "jalapeños", "jalapenos" -> veggies = "Jalapeños";
                default -> System.out.println("Sorry, we do not have that vegetable available.");
            }
        } while (veggies == null);

        return veggies;
    }
    //endregion

    public static String addCondiment(Scanner myScanner) {
        String condiment = null;
        String veggieMenu = """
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
            System.out.print(veggieMenu);
            System.out.print("Which condiment would you like: ");
            String condimentInput = myScanner.nextLine().trim().toLowerCase();

            if (condimentInput.isEmpty()) {
                System.out.print("Input cannot be empty.\n");
                continue;
            }

            if (condimentInput.equals("0") || condimentInput.equals("no") || condimentInput.equals("no condiment")) {
                return null;
            }

            switch (condimentInput) {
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

    private static int getMaxFilling(String size) {
        return switch (size) {
            case "Small" -> 2;
            case "Medium" -> 5;
            case "Large" -> 7;
            default -> 0;
        };
    }

    private static void addExtra(Scanner myScanner, List<String> fillings, int maxFilling, String size, String item) {
        boolean decided = false;

        if (fillings.size() >= maxFilling || item == null) {
            return;
        }

        String extra = "Extra " + item;
        if (fillings.contains(extra)) {
            System.out.println("How much " + extra + " do you need. I will add the most " + item + " that I can, trust me!");
            return;
        } else {
            fillings.add(item);
            System.out.println("Added " + item + "!");
        }

        do {
            System.out.print("Do you want extra " + item + "? (This reduces remaining filling space by 1) (yes/no): ");
            String answer = myScanner.nextLine().trim().toLowerCase();

            if (answer.equals("yes")) {
                if (fillings.size() + 1 < maxFilling){
                fillings.add("Extra " + item);
                System.out.println("Added Extra " + item + "!");
                decided = true;
                } else {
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

    public static List<String> promptFilling(Scanner myScanner, String size) {
        List<String> fillings = new ArrayList<>();
        int maxFilling = getMaxFilling(size);
        boolean done = false;

        String categoryMenu = """
                --------------------
                |   FILLING BAR    |
                --------------------
                |o 0) Back         |
                |o 1) Protein      |
                |o 2) Cheese       |
                |o 3) Vegetables   |
                |o 4) Done         |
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

            if (choice.equals("0") || choice.equals("back")) {
                return null;
            }

            switch (choice) {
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
                case "4", "four", "done" -> done = true;


                default -> {
                    System.out.println("Invalid Input, please enter Protein, Cheese, Vegetables, Done, Back, or 0-4.");
                }
            }
        }


        if (!done && fillings.size() == maxFilling) {
            System.out.println("Max of " + maxFilling + " items reached for a " + size + " empanada.");
        }

        return fillings;
    }

}