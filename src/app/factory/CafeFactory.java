package app.factory;

import app.beverage.Beverage;
import app.menu.FoodItem;

public interface CafeFactory {
  Beverage createSignatureCoffee();

  FoodItem createSignatureSandwich();
}
