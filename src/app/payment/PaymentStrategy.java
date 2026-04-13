package app.payment;

public interface PaymentStrategy {
  void pay(String orderId, double amount);
}
