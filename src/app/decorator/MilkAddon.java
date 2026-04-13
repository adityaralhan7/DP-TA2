package app.decorator;

import app.beverage.Beverage;

public class MilkAddon extends BeverageDecorator {
  public MilkAddon(Beverage base) {
    super(base);
  }

  @Override
  public String getName() {
    return base.getName();
  }

  @Override
  public double getPrice() {
    return base.getPrice() + 20.0;
  }

  @Override
  public String getDescription() {
    return base.getDescription() + ", Milk";
  }
}
