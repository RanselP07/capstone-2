package com.pluralsight;

import java.util.List;
import java.util.Scanner;

// This class handles the customers orders after the user inputs yes on the home screen.
public class OrderScreen {
    //region ----MENU----
    public static void menu() {
        Scanner myScanner = new Scanner(System.in);
        boolean done = false;
        boolean isDave = false;
        String customerName;
        String summary;

        do {
            // Prompts user for a name
            System.out.print("\nEnter your name: ");
            customerName = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty string
            if (customerName.isEmpty()) {
                System.out.println("Input cannot be empty.");
            }

            // This is to check if Dave is in my restaurant.
            switch (customerName) {
                case "dave", "dave dykes", "kingpin" -> {
                    isDave = true;
                }
            }
        }while (customerName.isEmpty());

        Order order = new Order(customerName);

        String orderScreen = """
                --------------------
                |   ORDER SCREEN   |
                --------------------
                |o 1) Empanadas    |
                |o 2) Drink        |
                |o 3) Side         |
                |o 4) Checkout     |
                |o 0) Cancel Order |
                --------------------
                """;

        do {
            // If the items in the order are not empty the print the running total.
            if (!(order.getItems().isEmpty())) {
                System.out.print("\n" + order.runningTotal());
            }

            // Prints the menu order.
            System.out.print("\n" + orderScreen);

            // Ask the user to enter what they would like to order.
            System.out.print("What would you like to order? (enter a number or the name shown on the order menu screen): ");
            String userInput = myScanner.nextLine().trim().toLowerCase();

            // Handles an empty user input.
            if (userInput.isEmpty()) {
                System.out.print("Input cannot be empty, please enter a number between 0-4 or the name on the order screen.\n");
                continue;
            }

            // This switch statement handles the users valid input. whether they type the number or the item on the order screen menu.
            switch (userInput) {
                // Cancels the order and returns to the home screen menu.
                case "0", "zero", "cancel", "cancel order" -> {
                    System.out.println("Order is canceled");
                    done = true;
                }
                // Sends the user to the empanada menu to start creating their empanada.
                case "1", "one", "empanada", "empanadas" -> {
                    // creates the empanada.
                    Empanada empanada = addEmpanada(myScanner, isDave);
                    // This will only run after the empanada is created.
                    if (empanada != null) {
                        order.addItem(empanada);
                        // Once the empanada is created the
                        System.out.println("\nCONGRATULATIONS!! You get " + empanada.getQuantity() + " free side of your choice with your order. if you choose to redeem it of course.");

                        // This adds the side of the users choice.
                        Side side = freeSide(myScanner, empanada.getSize(), empanada.getQuantity());
                        if (side != null) {
                            order.addItem(side);
                        }
                    }
                }
                // Sends the user to the drink menu to choose their drink.
                case "2", "two", "drink", "drinks" -> {
                    // Creates the drink.
                    Drink drink = addDrink(myScanner);
                    // This will only run after the drink is chosen.
                    if (drink != null) {
                        order.addItem(drink);
                    }
                }
                // Sends the user to the sides menu to choose their side (were unfortunately they will have to pay).
                case "3", "three", "side", "sides" -> {
                    // Creates the side
                    Side side = addSide(myScanner);
                    // This will only run after the side is chosen.
                    if (side != null) {
                        order.addItem(side);
                    }
                }
                case "4", "four", "checkout", "check" -> {
                    if(!(order.getItems().isEmpty())) {
                        order.checkout();
                        done = true;
                    } else {
                        System.out.println("You have not ordered anything!!");
                    }

                }
                default -> {
                    System.out.println("please enter a number between 0-4.");
                }

            }

        } while (!done);
    }

    //endregion

    // This method is to constructs the empanada.
    private static Empanada addEmpanada(Scanner myScanner, boolean isDave) {
        String type = EmpanadaMenu.promptType(myScanner);
        if (type == null) {
            return null;
        }

        String size = ItemPrompt.size(myScanner);
        if (size == null) {
            return null;
        }

        List<String> filling = EmpanadaMenu.promptFilling(myScanner, size, isDave);
        if (filling == null) {
            return null;
        }

        int quantity = ItemPrompt.quantity(myScanner);

        String condiment = EmpanadaMenu.addCondiment(myScanner);

        return new Empanada(quantity, size, type, filling, condiment);
    }

    // This method is to constructs the drink.
    private static Drink addDrink(Scanner myScanner) {
        String type = DrinkMenu.promptType(myScanner);
        if (type == null) {
            return null;
        }

        String flavor = DrinkMenu.promptFlavor(myScanner, type);
        if (flavor == null) {
            return null;
        }

        String size = ItemPrompt.size(myScanner);
        if (size == null) {
            return null;
        }

        int quantity = ItemPrompt.quantity(myScanner);

        return new Drink(quantity, size, type, flavor);
    }

    // This method is to constructs the side (were the user will have to pay).
    private static Side addSide(Scanner myScanner) {
        String type = SideMenu.promptType(myScanner);
        if (type == null) {
            return null;
        }

        String flavor = SideMenu.promptSide(myScanner, type);
        if (flavor == null) {
            return null;
        }

        String size;
        if (type.equalsIgnoreCase("chips")){
            size = "Medium";
        } else {
            size = ItemPrompt.size(myScanner);
            if (size == null) {
                return null;
            }
        }

        int quantity = ItemPrompt.quantity(myScanner);

        return new Side(quantity, size, type, flavor, false);
    }

    // This method is to constructs the FREE side.
    private static Side freeSide(Scanner myScanner, String size, int quantity) {
        String type = SideMenu.promptFreeType(myScanner);
        if (type == null) {
            return null;
        }

        String flavor = SideMenu.promptSide(myScanner, type);
        if (flavor == null) {
            return null;
        }

        return new Side(quantity, size, type, flavor, true);
    }

}
