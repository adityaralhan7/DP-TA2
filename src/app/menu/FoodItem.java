package app.menu;

public abstract class FoodItem implements MenuItem {
  private final String name;
  private final double price;

  protected FoodItem(String name, double price) {
    this.name = name;
    this.price = price;
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public double getPrice() {
    return price;
  }
}
