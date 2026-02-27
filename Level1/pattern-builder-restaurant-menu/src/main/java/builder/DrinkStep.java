package builder;

public interface DrinkStep {
    DrinkOption withDrink(String name);
    MenuBuilder skipDrink();
}
