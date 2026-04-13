package app.decorator;

import app.beverage.Beverage;

public class CaramelAddon extends BeverageDecorator {
  public CaramelAddon(Beverage base) {
    super(base);
  }

  @Override
  public String getName() {
    return base.getName();
  }

  @Override
  public double getPrice() {
    return base.getPrice() + 25.0;
  }

  @Override
  public String getDescription() {
    return base.getDescription() + ", Caramel";
  }
}
