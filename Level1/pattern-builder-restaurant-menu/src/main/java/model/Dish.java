package model;

import java.util.Objects;

public abstract class Dish {
    protected final String name;
    protected final boolean vegan;
    protected final boolean glutenFree;

    protected Dish(String name, boolean vegan, boolean glutenFree) {
        this.name = Objects.requireNonNull(name, "Dish name cannot be null");
        this.vegan = vegan;
        this.glutenFree = glutenFree;
    }

    public String getName() { return name; }
    public boolean isVegan() { return vegan; }
    public boolean isGlutenFree() { return glutenFree; }
}
