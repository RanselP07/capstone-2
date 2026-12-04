package com.pluralsight;

// This is an abstract class to handle repetitive contractors and getter in each item class.
public abstract class Item {
    private int quantity; // handles the quantity of each item.
    private String size; // handles the size of each item.
    private String type; // handles the type of each item.

    // abstract constructor.
    public Item(int quantity, String size, String type) {
        this.quantity = quantity;
        this.size = size;
        this.type = type;
    }

    //region ---GETTERS---
    public int getQuantity() {
        return quantity;
    }

    public String getSize() {
        return size;
    }

    public String getType() {
        return type;
    }
    //endregion
}
