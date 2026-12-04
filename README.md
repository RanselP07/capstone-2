# Dominican Empanada (Capstone 2)

A console-based Point-of-Sale (POS) application built in Java that allows customers to customize empanadas, sides, and drinks, track a live running total, and generate timestamped `.txt` checkout receipts.

## Features

- **Interactive CLI Menus:** Navigate smoothly between the Home Screen, Order Screen, and item customization menus using either menu numbers or item names.

- **Custom Empanada Builder:**
  - Choose from **White flour**, **Corn**, **Yuca**, or **Sweet plantain** dough.
  - Select **Small** (up to 2 fillings), **Medium** (up to 5 fillings), or **Large** (up to 7 fillings).
  - Add optional extra portions and condiments.
  - Ordering an empanada with **no fillings** automatically registers as a traditional **Yaniqueque** (which is just the fried empty dough).
  - **Free Side Promo:** Every empanada order unlocks a matching-size, matching-quantity free side (Salad or Hot side).
  - **Easter Egg ("Dave" Mode):** Entering the customer name `"Dave"` unlocks a **42-filling maximum** on any empanada size.

- **Drinks & Sides:**
  - **Drinks:** Soda, traditional Dominican juices (*Morir soñando*, *Chinola*, *Tamarindo*, etc.), and Water.
  - Drinks are available in **Small**, **Medium**, and **Large** sizes.
  - **Sides:** Salads, Hot sides, and Chips.

- **Live Running Total & Receipt Export:**
  - Displays the updated subtotal after every item is added.
  - Prints a formatted checkout summary.
  - Includes the current date and time using `LocalDateTime`.
  - Saves a timestamped `.txt` receipt.

## Receipt Format

Receipts are saved using the following naming format:

```text
receipt_yyyyMMdd_HHmmss.txt

```

## UML Diagrams

### Original UML

This was the original UML diagram created during the initial design phase of the project.

![Original UML](src/main/images/uml-original.png.png)

### Updated UML

This is the updated UML diagram after implementing and refining the application's classes, attributes, methods, and relationships.

![Updated UML](src/main/images/uml-updated.png.png)
