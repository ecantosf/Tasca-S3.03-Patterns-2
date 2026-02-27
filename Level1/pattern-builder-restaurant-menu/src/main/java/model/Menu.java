package model;

import java.util.Optional;

public class Menu {
    private final Starter starter;
    private final MainCourse mainCourse;
    private final Dessert dessert;
    private final Drink drink;

    private Menu(Builder builder) {
        this.starter = builder.starter;
        this.mainCourse = builder.mainCourse;
        this.dessert = builder.dessert;
        this.drink = builder.drink;
    }

    public Optional<Starter> getStarter() { return Optional.ofNullable(starter); }
    public MainCourse getMainCourse() { return mainCourse; }
    public Optional<Dessert> getDessert() { return Optional.ofNullable(dessert); }
    public Optional<Drink> getDrink() { return Optional.ofNullable(drink); }

    public static class Builder {
        private Starter starter;
        private MainCourse mainCourse;
        private Dessert dessert;
        private Drink drink;

        public Builder starter(Starter starter) {
            this.starter = starter;
            return this;
        }

        public Builder mainCourse(MainCourse mainCourse) {
            this.mainCourse = mainCourse;
            return this;
        }

        public Builder dessert(Dessert dessert) {
            this.dessert = dessert;
            return this;
        }

        public Builder drink(Drink drink) {
            this.drink = drink;
            return this;
        }

        public Menu build() {
            if (mainCourse == null) {
                throw new IllegalStateException("Main course is required");
            }
            return new Menu(this);
        }
    }
}