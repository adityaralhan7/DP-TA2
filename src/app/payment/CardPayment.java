package app.payment;

public class CardPayment implements PaymentStrategy {
  private final String cardLast4;

  public CardPayment(String cardLast4) {
    this.cardLast4 = cardLast4;
  }

  @Override
  public void pay(String orderId, double amount) {
    System.out.println("Card payment successful for " + orderId + " | Card: **** **** **** " + cardLast4
        + " | Amount: Rs " + String.format("%.2f", amount));
  }
}
