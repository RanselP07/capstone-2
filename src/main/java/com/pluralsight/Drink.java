package com.pluralsight;

// This class is to construct the drink based on the users input. It extends to the abstract class called item and implements the item interface for the price and summary.
public class Drink extends Item implements MenuItem {
    private String flavor; // This is to store the exact drink the user chose.

    // This is the drink constructor
    public Drink(int quantity, String size, String type, String flavor) {
        super(quantity, size, type);
        this.flavor = flavor;
    }

    // getter
    public String getFlavor() {
        return flavor;
    }

    // Calculate the price based on the size and how many the user ordered.
    @Override
    public double getPrice() {
        double price = 0;

        switch (getSize()) {
            case "Small" -> {
                if (getType().equalsIgnoreCase("water")) {
                    // if the user chooses water
                    price += getQuantity();
                } else {
                    // any other drink
                    price += (2 * getQuantity());
                }
            }
            case "Medium" -> {
                if (getType().equalsIgnoreCase("water")) {
                    price += (1.25 * getQuantity());
                } else {
                    price += (2.5 * getQuantity());
                }
            }
            case "Large" -> {
                if (getType().equalsIgnoreCase("water")) {
                    price += (1.5 * getQuantity());
                } else {
                    price += (3 * getQuantity());
                }
            }
            default -> {
                System.out.println("You have found a hidden bug, great job!! You are a master at breaking code.");
            }
        }
        return price;
    }

    // Summarizes the order of the user.
    @Override
    public String getSummary() {
        return getQuantity() + " " + getSize() + " " + getFlavor() + " - $" + String.format("%.2f", getPrice());
    }
}