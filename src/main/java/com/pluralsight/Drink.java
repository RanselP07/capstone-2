package com.pluralsight;


public class Drink extends Item implements MenuItem {
    private String flavor;

    public Drink(int quantity, String size, String type, String flavor) {
        super(quantity, size, type);
        this.flavor = flavor;
    }

    public String getFlavor() {
        return flavor;
    }

    // Calculate the price based on the size and how many they user ordered.
    @Override
    public double getPrice() {
        double price = 0;

        switch (getSize()) {
            case "Small" -> {
                price += (2 * getQuantity());
            }
            case "Medium" -> {
                price += (2.5 * getQuantity());
            }
            case "Large" -> {
                price += (3 * getQuantity());
            }
            default -> {
                price += 0;
            }
        }

        return price;
    }

    // Summarizes the order of the user.
    @Override
    public String getSummary() {
        String summary = null;

        if (getType().equalsIgnoreCase("water")) {
            summary = getQuantity() + " " + getSize() + " " + getFlavor() + " - FREE";
        } else {
            summary = getQuantity() + " " + getSize() + " " + getFlavor() + " - $" + String.format("%.2f", getPrice());
        }

        return summary;
    }
}