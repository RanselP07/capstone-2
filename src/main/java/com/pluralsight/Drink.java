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
                if (getType().equalsIgnoreCase("water")) {
                    price += getQuantity();
                } else {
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