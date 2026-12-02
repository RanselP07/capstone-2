package com.pluralsight;

import java.util.List;
import java.util.Scanner;

public class OrderScreen {
    // TODO: Create the Order class to store the items in the menu so that it can take in the info and print it.

    //region ----MENU----

    // Display the order screen menu.
    public static void menu() {
        Scanner myScanner = new Scanner(System.in);
        int input = 5;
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

            // Prompt the user to answer if they what they would like order or exit.
            System.out.print("What would you like to order? ");
            String userInput = myScanner.nextLine().trim().toLowerCase();

            // this is a try-catch for a user to handle invalid inputs.
            try {
                // Handles an empty input.
                if (userInput.isEmpty()) {
                    System.out.print("Input cannot be empty, please enter a number between 0-4.\n");
                    continue;
                }

                // handles the user input if he entered the number or the name of the item.
                input = switch (userInput) {
                    case "zero", "cancel", "cancel order" -> 0;
                    case "one", "item", "items" -> 1;
                    case "two", "drink", "drinks" -> 2;
                    case "three", "side", "sides" -> 3;
                    case "four", "checkout", "check" -> 4;
                    default -> Integer.parseInt(userInput);
                };

            } catch (NumberFormatException e) {
                // handles any other input that is NOT a valid integer.
                System.out.print("Invalid Input, please enter a number between 0-4.\n");
                continue;
            }

            // Routes valid input to place the order and exit via checkout or canceled order.
            //TODO: I am also missing the add items, add sides and teh checkout features.
            switch (input) {
                case 0 -> {
                    System.out.println("Order is canceled");
                }
                case 1 -> {
                    System.out.println("Add Empanada");
                    Empanada empanada = addEmpanada(myScanner);
                    System.out.println(empanada.getSummary());
                }
                case 2 -> {
                    Drink drink = addDrink(myScanner);
                    System.out.println(drink.getSummary());
                    //TODO: Don't forget to add the order to a list so that we are able to print it in the checkout!!
                }
                case 3 -> {
                    System.out.println("Add Sides");
                }
                case 4 -> {
                    System.out.println("Checkout");
                }
                default -> {
                    System.out.println("please enter a number between 0-4.");
                }
            }
        } while (!(input == 4 || input == 0));
    }

    //endregion

    public static Empanada addEmpanada(Scanner myScanner){
        String type = EmpanadaMenu.promptType(myScanner);
        String size = ItemPrompt.size(myScanner);
        List<String> filling = EmpanadaMenu.promptFilling(myScanner, size);
        int quantity = ItemPrompt.quantity(myScanner);

        return new Empanada(quantity, size, type, filling);
    }

    // Creates the drink order.
    public static Drink addDrink(Scanner myScanner){
        String type = DrinkMenu.promptType(myScanner);
        String flavor = DrinkMenu.promptFlavor(myScanner, type);
        String size = ItemPrompt.size(myScanner);
        int quantity = ItemPrompt.quantity(myScanner);

        return new Drink(quantity, size, type, flavor);
    }

    public void addSide(){

    }

    public void checkout(){

    }
}
