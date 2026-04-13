package app.observer;

public interface OrderObserver {
  void onOrderStatusChanged(String orderId, String status);
}
