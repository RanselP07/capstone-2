package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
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

    //region ---GETTERS---
    public String getCustomerName() {
        return customerName;
    }

    public List<MenuItem> getItems() {
        return items;
    }
    //endregion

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

        // for each item in the items array list, calculate the total.
        for (MenuItem item : this.items) {
            total += item.getPrice();
        }

        return total;
    }

    // Prints the checkout receipt with LocalDateTime and saves it to a .txt file.
    public void checkout() {
        String checkout = """
                ------------------------------------------------------
                |                     CHECKOUT                        |
                ------------------------------------------------------
                """;

        // Store today's local date and time and stores it in now
        LocalDateTime now = LocalDateTime.now();

        // way to format today's date and time.
        DateTimeFormatter displayFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter fileFormat = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

        // String to display the date we are going to see
        String dateTime = now.format(displayFormat);

        // Get string for the file name of each receipt.
        String fileName = "receipt_" + now.format(fileFormat) + ".txt";

        // prints the checkout banner.
        System.out.print(checkout);
        // prints the current day and time in this format: "yyyy-MM-dd HH:mm:ss"
        System.out.println("Date and Time: " + dateTime);

        // if the name is not empty, then print the name
        if (!customerName.isEmpty()) {
            System.out.println("Customer: " + customerName);
        }
        System.out.println("------------------------------------------------------");

        // if the item is empty print this message
        if (items.isEmpty()) {
            System.out.println("No items ordered.");
        } else {
            // Else print the summary of each item.
            for (int i = 0; i < items.size(); i++) {
                System.out.println("- " + items.get(i).getSummary());
            }
        }

        // This is to print the final price
        System.out.println("------------------------------------------------------");
        System.out.println("TOTAL: $" + String.format("%.2f", getTotal()));
        System.out.println("------------------------------------------------------\n");

        System.out.print("\nBack so soon!!\n");
        try {
            // Creates and write the info into a new file.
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

    // This is to get the current value as you add on to your order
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