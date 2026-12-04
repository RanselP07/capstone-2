package com.pluralsight;

import java.util.List;

// This class is to construct the drink based on the users input. It extends to the abstract class called item and implements the item interface for the price and summary.
public class Empanada extends Item implements MenuItem {
    private final List<String> filling; // This is to store the all the fillings the user chose.
    private final String condiments; // This is to store the condiment the user chose.

    // This is the empanada constructor
    public Empanada(int quantity, String size, String type, List<String> filling, String condiment) {
        super(quantity, size, type);
        this.filling = filling;
        this.condiments = condiment;
    }

    //region ---GETTERS---
    public List<String> getFilling() {
        return filling;
    }

    public String getCondiments() {
        return condiments;
    }
    //endregion

    // Calculate the price based on the size and how many the user ordered.
    @Override
    public double getPrice() {
        int proteinCount = 0; // Keep track of the protein.
        int extraProteins = 0;
        int cheeseCount = 0; // Keep track of the cheese.
        int extraCheese = 0;
        double price = 0; // Keep track of the price.

        // Checks if the filling list is empty. if it's not then it will run what is inside the brackets.
        if (!(this.filling.isEmpty())) {
            // This for each loop runs through each item in the filing list.
            for (String item : this.filling) {
                switch (item) {
                    // If it finds the item is a protein then the protein count will go up by 1.
                    case "Beef", "Chicken", "Pork", "Chorizo", "Shrimp", "Steak", "Salmon", "Extra Beef",
                         "Extra Chicken", "Extra Pork", "Extra Chorizo", "Extra Shrimp", "Extra Steak",
                         "Extra Salmon" -> {
                        proteinCount++;
                    }
                    // If it finds the item is a cheese then the cheese count will go up by 1.
                    case "Mozzarella", "Cheddar", "Monterey Jack", "White", "Gouda", "Provolone", "Colby Jack",
                         "Extra Mozzarella", "Extra Cheddar", "Extra Monterey Jack", "Extra White", "Extra Gouda",
                         "Extra Provolone", "Extra Colby Jack" -> {
                        cheeseCount++;
                    }
                    default -> {
                        System.out.println("You have found a hidden bug, great job!! You are a master at breaking code.");
                    }
                }
            }

            // this checks if the more than 1 protein OR more than 1 cheese.
            if (proteinCount > 1 || cheeseCount > 1) {
                // this is to calculate the EXTRA protein that the user chose.
                extraProteins = proteinCount - 1;
                if (extraProteins < 0) {
                    extraProteins = 0;
                }

                // this is to calculate the EXTRA cheese that the user chose.
                extraCheese = cheeseCount - 1;
                if (extraCheese < 0) {
                    extraCheese = 0;
                }

                // This reset the protein count if there is 1 or more EXTRA protein.
                if (extraProteins > 0) {
                    proteinCount = 1;
                }

                // // This reset the cheese count if there is 1 or more EXTRA cheese.
                if (extraCheese > 0) {
                    cheeseCount = 1;
                }
            }

            // This switch statement calculates the price based on the users filling selection and size.
            switch (getSize()) {
                case "Small" ->
                        price = 1 + (proteinCount) + (.75 * cheeseCount) + (0.5 * extraProteins) + (0.25 * extraCheese);
                case "Medium" ->
                        price = 2 + (2 * proteinCount) + (1.5 * cheeseCount) + (extraProteins) + (0.5 * extraCheese);
                case "Large" ->
                        price = 3 + (3 * proteinCount) + (2.25 * cheeseCount) + (1.5 * extraProteins) + (0.75 * extraCheese);
                default -> price += 0;
            }
        }

        // If the filling is empty then it will charge them for the plain empanada. which is called a "yaniqueque".
        if (filling.isEmpty()) {
            switch (getSize()) {
                case "Small" -> price = 1;
                case "Medium" -> price = 2;
                case "Large" -> price = 3;
                default -> price += 0;
            }
        }

        // This will return the price of 1 empanada times the quantity the user wants of set empanada.
        return price * getQuantity();
    }

    @Override
    public String getSummary() {
        String summary;

        // if the filling is empty then this is what it will print. But if it's not then it will print the empanada they created.
        if (getFilling().isEmpty()) {
            summary = getQuantity() + " " + getSize() + " Yaniqueque" + " - $" + String.format("%.2f", getPrice());
        } else {
            summary = getQuantity() + " " + getSize() + " " + getType() + " empanada with " + getFilling() + " - $" + String.format("%.2f", getPrice());
        }

        // this will add the condiment they chose (if they choose to add any).
        if (condiments != null){
            summary += "\nCondiment: " + getCondiments();
        }

        return summary;
    }
}
