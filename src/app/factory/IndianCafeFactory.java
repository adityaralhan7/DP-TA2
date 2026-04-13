package app.factory;

import app.beverage.Beverage;
import app.beverage.MasalaCoffee;
import app.menu.FoodItem;
import app.menu.PaneerTikkaSandwich;

public class IndianCafeFactory implements CafeFactory {
  @Override
  public Beverage createSignatureCoffee() {
    return new MasalaCoffee();
  }

  @Override
  public FoodItem createSignatureSandwich() {
    return new PaneerTikkaSandwich();
  }
}
