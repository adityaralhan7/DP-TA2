package app.factory;

import app.beverage.Beverage;
import app.beverage.Espresso;
import app.menu.FocacciaSandwich;
import app.menu.FoodItem;

public class ItalianCafeFactory implements CafeFactory {
  @Override
  public Beverage createSignatureCoffee() {
    return new Espresso();
  }

  @Override
  public FoodItem createSignatureSandwich() {
    return new FocacciaSandwich();
  }
}
