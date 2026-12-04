package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Stores the items in the order, calculates totals, and prints/saves the receipt.
public class Order {
    private String customerName;
    private List<MenuItem> items;

    public Order(String customerName) {
        this.customerName = customerName;
        this.items = new ArrayList<>();
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    // Adds any MenuItem (Empanada, Side, or Drink) to the order.
    public void addItem(MenuItem item) {
        if (item == null) {
            return;
        }
        items.add(item);
    }

    // Adds up the price of every item in the order.
    public double getTotal() {
        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    // Prints the current subtotal during ordering.
    public void printRunningTotal() {
        System.out.println("Running Total: $" + String.format("%.2f", getTotal()));
    }

    // Prints the checkout receipt with LocalDateTime and saves it to a .txt file.
    public void checkout() {
        String checkout = """
                ------------------------------------------------------
                |                     CHECKOUT                        |
                ------------------------------------------------------
                """;

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter displayFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter fileFormat = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

        String dateTime = now.format(displayFormat);
        String fileName = "receipt_" + now.format(fileFormat) + ".txt";

        System.out.print(checkout);
        System.out.println("Date and Time: " + dateTime);

        if (!customerName.isEmpty()) {
            System.out.println("Customer: " + customerName);
        }
        System.out.println("------------------------------------------------------");

        if (items.isEmpty()) {
            System.out.println("No items ordered.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.println("- " + items.get(i).getSummary());
            }
        }

        System.out.println("------------------------------------------------------");
        System.out.println("TOTAL: $" + String.format("%.2f", getTotal()));
        System.out.println("------------------------------------------------------\n");

        try {
            BufferedWriter bufWriter = new BufferedWriter(new FileWriter("src/main/resources/" + fileName));
            bufWriter.write(checkout);
            bufWriter.write("Date and Time: " + dateTime + "\n");
            bufWriter.write("Customer: " + customerName + "\n");

            bufWriter.write(runningTotal());

            bufWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String runningTotal() {
        String runningTotal;

        runningTotal = "------------------------------------------------------\n";

        for (MenuItem item : items) {
            runningTotal += "- " + item.getSummary() + "\n";
        }


        runningTotal += "------------------------------------------------------\n";
        runningTotal += "TOTAL: $" + String.format("%.2f", getTotal()) + "\n";
        runningTotal += "------------------------------------------------------\n";

        return  runningTotal;
    }

}