package app.order;

import app.observer.OrderObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Order {
  private static final AtomicInteger ID_SEQ = new AtomicInteger(1);

  private final String orderId;
  private final List<String> itemDescriptions;
  private final List<OrderObserver> observers;
  private double total;
  private OrderStatus status;

  public Order() {
    this.orderId = String.format("ORD-%03d", ID_SEQ.getAndIncrement());
    this.itemDescriptions = new ArrayList<>();
    this.observers = new ArrayList<>();
    this.total = 0.0;
    this.status = OrderStatus.CREATED;
  }

  public String getOrderId() {
    return orderId;
  }

  public double getTotal() {
    return total;
  }

  public OrderStatus getStatus() {
    return status;
  }

  public List<String> getItemDescriptions() {
    return new ArrayList<>(itemDescriptions);
  }

  public void addItem(String description, double price) {
    itemDescriptions.add(description + " (Rs " + String.format("%.2f", price) + ")");
    total += price;
  }

  public void attachObserver(OrderObserver observer) {
    observers.add(observer);
  }

  public void setStatus(OrderStatus newStatus) {
    this.status = newStatus;
    notifyObservers();
  }

  private void notifyObservers() {
    for (OrderObserver observer : observers) {
      observer.onOrderStatusChanged(orderId, status.name());
    }
  }
}
