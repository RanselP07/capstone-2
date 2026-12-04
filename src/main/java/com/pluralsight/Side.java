package com.pluralsight;

// This class is to construct the side based on the users input. It extends to the abstract class called item and implements the item interface for the price and summary.
public class Side extends Item implements MenuItem {
    private String sideItem; // This is to store the exact side the user chose.
    private boolean free; // This is to check if the user get a free side or not.

    // This is the side constructor
    public Side(int quantity, String size, String type, String sideItem, boolean free) {
        super(quantity, size, type);
        this.sideItem = sideItem;
        this.free = free;
    }


    //region ---GETTERS---
    public String getSideItem() {
        return sideItem;
    }

    public boolean isFree() {
        return free;
    }
    //endregion

    // Calculate the price based on whether it's free, the size and how many the user ordered.
    @Override
    public double getPrice() {
        double price = 0;

        // Check if free is true. If it is then price is set to 0
        if (isFree()) {
            return price;
        }

        // If the user selects chips, the total will return $1.50
        if (getType().equalsIgnoreCase("chips")) {
            return 1.5;
        } else {
            // Else the other sides are set price based on price and quantity.
            switch (getSize()) {
                case "Small" -> {
                    price += (1.25 * getQuantity());
                }
                case "Medium" -> {
                    price += (2 * getQuantity());
                }
                case "Large" -> {
                    price += (3 * getQuantity());
                }
                default -> {}
            }

            return price;
        }
    }

    // Summarizes the order of the user.
    @Override
    public String getSummary() {
        // If the side is free.
        if (isFree()){
            return getQuantity() + " " + getSize() + " " + getSideItem() + " - FREE";
        } else if (getType().equalsIgnoreCase("chips")){
            return getQuantity() + " " + getSideItem() + " - $" + String.format("%.2f", getPrice());
        } else{
            // Else the side has a price.
            return getQuantity() + " " + getSize() + " " + getSideItem() + " - $" + String.format("%.2f", getPrice());
        }
    }
}
