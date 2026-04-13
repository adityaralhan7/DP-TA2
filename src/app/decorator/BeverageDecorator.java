package app.decorator;

import app.beverage.Beverage;

public abstract class BeverageDecorator implements Beverage {
  protected final Beverage base;

  protected BeverageDecorator(Beverage base) {
    this.base = base;
  }
}
