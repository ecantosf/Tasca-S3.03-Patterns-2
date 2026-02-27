package model;

public class Dessert extends Dish  {
    private final boolean isCoffee;

    public Dessert(String name, boolean vegan, boolean glutenFree, boolean isCoffee) {
        super(name, vegan, glutenFree);
        this.isCoffee = isCoffee;
    }

    public boolean isCoffee() { return isCoffee; }
}
