package builder;

public interface DessertStep {
    DessertOption withDessert(String name);
    DessertOption withCoffee(String name);
    DrinkStep skipDessert();
}