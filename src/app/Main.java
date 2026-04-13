package app;

import app.beverage.Beverage;
import app.decorator.CaramelAddon;
import app.decorator.MilkAddon;
import app.decorator.WhipAddon;
import app.factory.CafeFactory;
import app.factory.IndianCafeFactory;
import app.factory.ItalianCafeFactory;
import app.menu.FoodItem;
import app.observer.CustomerMobileApp;
import app.observer.KitchenDisplay;
import app.order.Order;
import app.order.OrderService;
import app.payment.PaymentStrategy;
import app.payment.CardPayment;
import app.payment.UpiPayment;

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    OrderService orderService = new OrderService();

    System.out.println("===== Smart Cafe Pattern Integration Demo =====");
    int orderCount = askInt(scanner, "How many orders do you want to place? (1-5): ", 1, 5);

    for (int i = 1; i <= orderCount; i++) {
      System.out.println("\n-------- Configure Order " + i + " --------");
      String customer = askNonEmpty(scanner, "Enter customer name: ");
      String counter = "Counter-" + i;

      CafeFactory cafeFactory = askCafeFactory(scanner);

      boolean withMilk = askYesNo(scanner, "Add Milk? (y/n): ");
      boolean withCaramel = askYesNo(scanner, "Add Caramel? (y/n): ");
      boolean withWhip = askYesNo(scanner, "Add Whip? (y/n): ");

      Order order = createOrder(
          cafeFactory,
          withMilk,
          withCaramel,
          withWhip,
          customer,
          counter);

      PaymentStrategy paymentStrategy = askPaymentStrategy(scanner);
      orderService.processOrder(order, paymentStrategy);
    }

    System.out.println("\nAll orders served successfully.");
    scanner.close();
  }

  private static CafeFactory askCafeFactory(Scanner scanner) {
    int choice = askInt(
        scanner,
        "Choose cafe theme: 1. Indian  2. Italian : ",
        1,
        2);

    if (choice == 1) {
      return new IndianCafeFactory();
    }
    return new ItalianCafeFactory();
  }

  private static PaymentStrategy askPaymentStrategy(Scanner scanner) {
    int choice = askInt(
        scanner,
        "Choose payment mode: 1. UPI  2. Card : ",
        1,
        2);

    if (choice == 1) {
      String upiId = askNonEmpty(scanner, "Enter UPI ID: ");
      return new UpiPayment(upiId);
    }

    String cardLast4 = askInt(scanner, "Enter last 4 digits of card: ", 1000, 9999) + "";
    return new CardPayment(cardLast4);
  }

  private static int askInt(Scanner scanner, String prompt, int min, int max) {
    while (true) {
      System.out.print(prompt);
      String raw = scanner.nextLine().trim();
      try {
        int value = Integer.parseInt(raw);
        if (value >= min && value <= max) {
          return value;
        }
      } catch (NumberFormatException ignored) {
      }
      System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
    }
  }

  private static boolean askYesNo(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim().toLowerCase();
      if ("y".equals(input) || "yes".equals(input)) {
        return true;
      }
      if ("n".equals(input) || "no".equals(input)) {
        return false;
      }
      System.out.println("Invalid input. Please enter y or n.");
    }
  }

  private static String askNonEmpty(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String value = scanner.nextLine().trim();
      if (!value.isEmpty()) {
        return value;
      }
      System.out.println("Input cannot be empty.");
    }
  }

  private static Order createOrder(
      CafeFactory factory,
      boolean withMilk,
      boolean withCaramel,
      boolean withWhip,
      String customer,
      String counter) {
    Beverage beverage = factory.createSignatureCoffee();
    if (withMilk) {
      beverage = new MilkAddon(beverage);
    }
    if (withCaramel) {
      beverage = new CaramelAddon(beverage);
    }
    if (withWhip) {
      beverage = new WhipAddon(beverage);
    }

    FoodItem sandwich = factory.createSignatureSandwich();

    Order order = new Order();
    order.addItem(beverage.getDescription(), beverage.getPrice());
    order.addItem(sandwich.getName(), sandwich.getPrice());
    order.attachObserver(new CustomerMobileApp(customer));
    order.attachObserver(new KitchenDisplay(counter));

    return order;
  }
}
