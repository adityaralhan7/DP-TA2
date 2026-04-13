package app.order;

import app.payment.PaymentStrategy;

public class OrderService {
  public void processOrder(Order order, PaymentStrategy paymentStrategy) {
    printOrderSummary(order);
    paymentStrategy.pay(order.getOrderId(), order.getTotal());

    order.setStatus(OrderStatus.RECEIVED);
    order.setStatus(OrderStatus.PREPARING);
    order.setStatus(OrderStatus.READY);
    order.setStatus(OrderStatus.COMPLETED);
  }

  private void printOrderSummary(Order order) {
    System.out.println("\n================ ORDER SUMMARY ================");
    System.out.println("Order ID: " + order.getOrderId());
    for (String item : order.getItemDescriptions()) {
      System.out.println("- " + item);
    }
    System.out.println("Total Bill: Rs " + String.format("%.2f", order.getTotal()));
    System.out.println("===============================================");
  }
}
