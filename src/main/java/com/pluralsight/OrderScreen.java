package com.pluralsight;

import java.util.List;
import java.util.Scanner;

public class OrderScreen {
    // TODO: Create the Order class to store the items in the menu so that it can take in the info and print it.

    //region ----MENU----

    public static void menu() {
        Scanner myScanner = new Scanner(System.in);
        boolean done = false;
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
            System.out.print("\n" + orderScreen + "\n");

            System.out.print("What would you like to order? ");
            String userInput = myScanner.nextLine().trim().toLowerCase();

            if (userInput.isEmpty()) {
                System.out.print("Input cannot be empty, please enter a number between 0-4.\n");
                continue;
            }

            switch (userInput) {
                case "0", "zero", "cancel", "cancel order" -> {
                    System.out.println("Order is canceled");
                    done = true;
                }
                case "1", "one", "empanada", "empanadas" -> {
                    Empanada empanada = addEmpanada(myScanner);
                    if (empanada != null) {
                        System.out.println(empanada.getSummary());
                        System.out.println("CONGRATULATIONS!! You get " + empanada.getQuantity() + " free side of your choice with your order.");
                        Side side = freeSide(myScanner, empanada.getSize(), empanada.getQuantity());
                        if (side != null) {
                            System.out.println(empanada.getSummary());
                            System.out.println(side.getSummary());
                        } else {
                            System.out.println(empanada.getSummary());
                        }
                    }
                }
                case "2", "two", "drink", "drinks" -> {
                    Drink drink = addDrink(myScanner);
                    if (drink != null) {
                        System.out.println(drink.getSummary());
                    }
                    //TODO: Don't forget to add the order to a list so that we are able to print it in the checkout!!
                }
                case "3", "three", "side", "sides" -> {
                    Side side = addSide(myScanner);
                    if (side != null) {
                        System.out.println(side.getSummary());
                    }
                }
                case "4", "four", "checkout", "check" -> {
                    System.out.println("Checkout");
                    done = true;
                }
                default -> {
                    System.out.println("please enter a number between 0-4.");
                }
            }
        } while (!done);
    }

    //endregion

    public static Empanada addEmpanada(Scanner myScanner) {
        String type = EmpanadaMenu.promptType(myScanner);
        if (type == null) {
            return null;
        }

        String size = ItemPrompt.size(myScanner);
        if (size == null) {
            return null;
        }

        List<String> filling = EmpanadaMenu.promptFilling(myScanner, size);
        if (filling == null) {
            return null;
        }

        int quantity = ItemPrompt.quantity(myScanner);

        String condiment = EmpanadaMenu.addCondiment(myScanner);

        return new Empanada(quantity, size, type, filling, condiment);
    }

    public static Drink addDrink(Scanner myScanner) {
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

    public static Side addSide(Scanner myScanner) {
        String type = SideMenu.promptType(myScanner);
        if (type == null) {
            return null;
        }

        String flavor = SideMenu.promptSide(myScanner, type);
        if (flavor == null) {
            return null;
        }

        String size = ItemPrompt.size(myScanner);
        if (size == null) {
            return null;
        }

        int quantity = ItemPrompt.quantity(myScanner);

        return new Side(quantity, size, type, flavor, false);
    }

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

    public void checkout() {

    }
}
