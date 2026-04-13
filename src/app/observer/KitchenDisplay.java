package app.observer;

public class KitchenDisplay implements OrderObserver {
  private final String counterName;

  public KitchenDisplay(String counterName) {
    this.counterName = counterName;
  }

  @Override
  public void onOrderStatusChanged(String orderId, String status) {
    System.out.println("[Kitchen Display - " + counterName + "] Tracking " + orderId + " -> " + status);
  }
}
