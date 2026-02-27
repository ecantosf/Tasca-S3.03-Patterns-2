package model;

import java.util.Objects;

public class Drink {
    private final String name;
    private final boolean vegan;
    private final boolean glutenFree;

    public Drink(String name, boolean vegan, boolean glutenFree) {
        this.name = Objects.requireNonNull(name, "Drink name cannot be null");
        this.vegan = vegan;
        this.glutenFree = glutenFree;
    }

    public String getName() { return name; }
    public boolean isVegan() { return vegan; }
    public boolean isGlutenFree() { return glutenFree; }
}