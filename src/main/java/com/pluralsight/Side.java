package com.pluralsight;

public class Side extends Item implements MenuItem {
    private String sideItem;
    private boolean free;

    public Side(int quantity, String size, String type, String sideItem, boolean free) {
        super(quantity, size, type);
        this.sideItem = sideItem;
        this.free = free;
    }

    public String getSideItem() {
        return sideItem;
    }

    public boolean isFree() {
        return free;
    }

    @Override
    public double getPrice() {
        double price = 0;

        if (isFree()) {
            return price;
        }

        if (getType().equalsIgnoreCase("chips")) {
            return 1.5;
        } else {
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
                default -> {
                }
            }

            return price;
        }
    }

    @Override
    public String getSummary() {
        if (isFree()){
            return getQuantity() + " " + getSize() + " " + getSideItem() + " - FREE";
        } else{
            return getQuantity() + " " + getSize() + " " + getSideItem() + " - $" + String.format("%.2f", getPrice());
        }
    }
}
