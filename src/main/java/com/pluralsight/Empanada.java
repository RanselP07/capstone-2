package com.pluralsight;

import java.util.List;

public class Empanada extends Item implements MenuItem {
    private List<String> filling;

    public Empanada(int quantity, String size, String type, List<String> filling) {
        super(quantity, size, type);
        this.filling = filling;
    }

    public List<String> getFilling() {
        return filling;
    }


    @Override
    public double getPrice() {
        double price = 0;

        switch (getSize()) {
            case "Small" -> {
                if (this.filling.isEmpty()){
                    price = getQuantity();
                }else {
                    price += (3.75 * getQuantity());
                }
            }
            case "Medium" -> {
                if (this.filling.isEmpty()){
                    price += (1.5 * getQuantity());
                } else {
                    price += (3.75 * getQuantity());
                }
            }
            case "Large" -> {
                if (this.filling.isEmpty()) {
                    price += (2 * getQuantity());
                }else {
                    price += (5 * getQuantity());
                }
            }
            default -> {
                price += 0;
            }
        }

        return price;
    }

    @Override
    public String getSummary() {
        String summary= null;
        if (getFilling().isEmpty()){
            summary = getQuantity() + " " + getSize() + " Yaniqueque" + " - $" + String.format("%.2f", getPrice());
        } else {
            summary = getQuantity() + " " + getSize() + " " + getType() + " empanada with " + getFilling() + " - $" + String.format("%.2f", getPrice());
        }

        return summary;
    }
}
