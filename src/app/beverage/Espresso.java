package app.beverage;

public class Espresso implements Beverage {
  @Override
  public String getName() {
    return "Espresso";
  }

  @Override
  public double getPrice() {
    return 110.0;
  }

  @Override
  public String getDescription() {
    return getName();
  }
}
