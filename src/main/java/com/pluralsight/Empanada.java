package com.pluralsight;

import java.util.List;

public class Empanada extends Item implements MenuItem {
    private List<String> filling;
    private String condiments;

    public Empanada(int quantity, String size, String type, List<String> filling, String condiment) {
        super(quantity, size, type);
        this.filling = filling;
        this.condiments = condiment;
    }

    public List<String> getFilling() {
        return filling;
    }

    public String getCondiments() {
        return condiments;
    }

    @Override
    public double getPrice() {
        int proteinCount = 0;
        int cheeseCount = 0;
        double price = 0;

        if (!(this.filling.isEmpty())) {
            for (String item : this.filling) {
                switch (item) {
                    case "Beef", "Chicken", "Pork", "Chorizo", "Shrimp", "Steak", "Salmon" -> {
                        proteinCount++;
                    }
                    case "Mozzarella", "Cheddar", "Monterey Jack", "White", "Gouda", "Provolone", "Colby Jack" -> {
                        cheeseCount++;
                    }
                    default -> {
                    }
                }
            }

            int extraProteins = proteinCount - 1;
            if (extraProteins < 0) {
                extraProteins = 0;
            }

            int extraCheese = cheeseCount - 1;
            if (extraCheese < 0) {
                extraCheese = 0;
            }

            switch (getSize()) {
                case "Small" -> price = 2.5 + (0.5 * extraProteins) + (0.25 * extraCheese);
                case "Medium" -> price = 3.75 + (1.0 * extraProteins) + (0.5 * extraCheese);
                case "Large" -> price = 5 + (1.5 * extraProteins) + (0.75 * extraCheese);
                default -> price += 0;
            }
        }



        if (filling.isEmpty()) {
            switch (getSize()) {
                case "Small" -> price = 1;
                case "Medium" -> price = 1.5;
                case "Large" -> price = 2;
                default -> price += 0;

            }
        }

        return price * getQuantity();
    }

    @Override
    public String getSummary() {
        String summary = null;
        if (getFilling().isEmpty()) {
            summary = getQuantity() + " " + getSize() + " Yaniqueque" + " - $" + String.format("%.2f", getPrice());
        } else {
            summary = getQuantity() + " " + getSize() + " " + getType() + " empanada with " + getFilling() + " - $" + String.format("%.2f", getPrice());
        }

        if (condiments != null){
            summary += "\nCondiment: " + getCondiments();
        }

        return summary;
    }
}
