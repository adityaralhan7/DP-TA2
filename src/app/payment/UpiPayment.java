package app.payment;

public class UpiPayment implements PaymentStrategy {
  private final String upiId;

  public UpiPayment(String upiId) {
    this.upiId = upiId;
  }

  @Override
  public void pay(String orderId, double amount) {
    System.out.println("UPI payment successful for " + orderId + " | UPI ID: " + upiId + " | Amount: Rs "
        + String.format("%.2f", amount));
  }
}
