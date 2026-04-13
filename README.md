# Smart Cafe - Design Pattern Integration in Java

## Group Activity Overview

Smart Cafe is a Java-based console application designed for the Design Pattern Integration activity. It simulates a smart cafe ordering system where a customer can choose a cafe theme, customize a beverage, place an order, select a payment option, and track the order until completion.

The purpose of the project is not just to list patterns separately, but to combine them into one working application that feels practical and complete.

## Application Abstract

The Smart Cafe system demonstrates how object-oriented design patterns can be used together in a real workflow. A factory creates menu items based on the selected cafe theme, decorators add extra ingredients to beverages at runtime, and observers notify different displays whenever the order status changes. The application also supports multiple payment methods through a strategy-based payment layer.

This integration makes the code flexible, scalable, and easy to extend. New cafe themes, drink add-ons, or payment methods can be added without changing the entire application structure.

## Pattern Usage

| Category   | Pattern Name     | Usage in Smart Cafe                                       |
| ---------- | ---------------- | --------------------------------------------------------- |
| Creational | Abstract Factory | Creates theme-based food and beverage items               |
| Structural | Decorator        | Adds drink customizations such as milk, caramel, and whip |
| Behavioral | Observer         | Sends live order updates to customer and kitchen displays |

Additional pattern:

| Category   | Pattern Name | Usage in Smart Cafe                            |
| ---------- | ------------ | ---------------------------------------------- |
| Behavioral | Strategy     | Handles payment selection such as UPI and Card |

## Key Features

- Interactive console input for order creation
- Indian and Italian cafe themes
- Beverage customization at runtime
- Real-time order status tracking
- Separate customer and kitchen notifications
- Support for multiple orders in one run
- Clean and modular package structure

## How the Application Works

1. The user enters the number of orders.
2. For each order, the user provides the customer name and selects a cafe theme.
3. The selected factory creates the matching coffee and sandwich.
4. Beverage decorators add optional extras without modifying the base drink.
5. The payment strategy processes the chosen payment method.
6. Observers display order updates as the order moves through each stage.

## Sample Output Flow

- Order created
- Payment completed
- Status changed to received
- Status changed to preparing
- Status changed to ready
- Status changed to completed

## How to Run

Open PowerShell in the project folder and run:

1. `javac -d out (Get-ChildItem -Recurse -Path .\src -Filter *.java | ForEach-Object { $_.FullName })`
2. `java -cp out app.Main`

## Project Structure

- `src/app/Main.java` - main application and user input flow
- `src/app/factory` - Abstract Factory classes
- `src/app/decorator` - beverage add-on decorators
- `src/app/observer` - status notification classes
- `src/app/payment` - payment strategy classes
- `src/app/order` - order model and processing logic

## Notes

- The file `report-template.txt` is intentionally excluded from the repository.
- The application is fully Java-based and does not use any frontend framework.
