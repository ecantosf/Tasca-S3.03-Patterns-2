package model;

import java.util.Optional;

public class MainCourse extends Dish {
    private final String supplement;

    public MainCourse(String name, boolean vegan, boolean glutenFree, String supplement) {
        super(name, vegan, glutenFree);
        this.supplement = supplement;
    }

    public Optional<String> getSupplement() {
        return Optional.ofNullable(supplement);
    }
}