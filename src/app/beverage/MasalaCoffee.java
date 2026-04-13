package app.beverage;

public class MasalaCoffee implements Beverage {
  @Override
  public String getName() {
    return "Masala Coffee";
  }

  @Override
  public double getPrice() {
    return 90.0;
  }

  @Override
  public String getDescription() {
    return getName();
  }
}
