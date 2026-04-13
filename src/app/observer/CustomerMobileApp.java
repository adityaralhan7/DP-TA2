package app.observer;

public class CustomerMobileApp implements OrderObserver {
  private final String customerName;

  public CustomerMobileApp(String customerName) {
    this.customerName = customerName;
  }

  @Override
  public void onOrderStatusChanged(String orderId, String status) {
    System.out.println("[Customer App - " + customerName + "] Order " + orderId + " is now: " + status);
  }
}
