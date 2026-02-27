package builder;

import model.*;

public class MenuBuilderImpl implements
        StarterStep,
        StarterOption,
        MainCourseStep,
        MainCourseOption,
        DessertStep,
        DessertOption,
        DrinkStep,
        DrinkOption,
        MenuBuilder {

    private enum Step {
        START, STARTER, MAIN_COURSE, DESSERT, DRINK, DONE
    }

    private Step currentStep = Step.START;

    // Starter fields
    private String starterName;
    private boolean starterVegan;
    private boolean starterGlutenFree;

    // Main course fields
    private String mainCourseName;
    private boolean mainCourseVegan;
    private boolean mainCourseGlutenFree;
    private String mainCourseSupplement;

    // Dessert fields
    private String dessertName;
    private boolean dessertIsCoffee;
    private boolean dessertVegan;
    private boolean dessertGlutenFree;

    // Drink fields
    private String drinkName;
    private boolean drinkVegan;
    private boolean drinkGlutenFree;

    // Built objects
    private Starter starter;
    private MainCourse mainCourse;
    private Dessert dessert;
    private Drink drink;

    private MenuBuilderImpl() {}

    public static StarterStep builder() {
        return new MenuBuilderImpl();
    }

    // Commit helpers
    private void commitStarter() {
        if (starter == null && starterName != null) {
            starter = new Starter(starterName, starterVegan, starterGlutenFree);
            starterName = null;
        }
    }

    private void commitMainCourse() {
        if (mainCourse == null && mainCourseName != null) {
            mainCourse = new MainCourse(mainCourseName, mainCourseVegan, mainCourseGlutenFree, mainCourseSupplement);
            mainCourseName = null;
            mainCourseSupplement = null;
        }
    }

    private void commitDessert() {
        if (dessert == null && dessertName != null) {
            dessert = new Dessert(dessertName, dessertVegan, dessertGlutenFree, dessertIsCoffee);
            dessertName = null;
        }
    }

    private void commitDrink() {
        if (drink == null && drinkName != null) {
            drink = new Drink(drinkName, drinkVegan, drinkGlutenFree);
            drinkName = null;
        }
    }

    // StarterStep
    @Override
    public StarterOption withStarter(String name) {
        if (currentStep != Step.START) throw new IllegalStateException("Cannot add starter now");
        starterName = name;
        starterVegan = false;
        starterGlutenFree = false;
        currentStep = Step.STARTER;
        return this;
    }

    @Override
    public MainCourseStep skipStarter() {
        if (currentStep != Step.START) throw new IllegalStateException("Cannot skip starter now");
        starter = null;
        currentStep = Step.MAIN_COURSE;
        return this;
    }

    // MainCourseStep
    @Override
    public MainCourseOption withMainCourse(String name) {
        if (currentStep == Step.START || currentStep == Step.STARTER) {
            if (currentStep == Step.STARTER) commitStarter();
            currentStep = Step.MAIN_COURSE;
        }
        if (currentStep != Step.MAIN_COURSE) throw new IllegalStateException("Must be in main course step");
        mainCourseName = name;
        mainCourseVegan = false;
        mainCourseGlutenFree = false;
        mainCourseSupplement = null;
        return this;
    }

    // MainCourseOption
    @Override
    public MainCourseOption withSupplement(String supplement) {
        if (currentStep != Step.MAIN_COURSE) throw new IllegalStateException("Cannot set supplement now");
        mainCourseSupplement = supplement;
        return this;
    }

    // DessertStep
    @Override
    public DessertOption withDessert(String name) {
        if (currentStep == Step.MAIN_COURSE) {
            commitMainCourse();
            currentStep = Step.DESSERT;
        }
        if (currentStep != Step.DESSERT) throw new IllegalStateException("Must be in dessert step");
        dessertName = name;
        dessertIsCoffee = false;
        dessertVegan = false;
        dessertGlutenFree = false;
        return this;
    }

    @Override
    public DessertOption withCoffee(String name) {
        if (currentStep == Step.MAIN_COURSE) {
            commitMainCourse();
            currentStep = Step.DESSERT;
        }
        if (currentStep != Step.DESSERT) throw new IllegalStateException("Must be in dessert step");
        dessertName = name;
        dessertIsCoffee = true;
        dessertVegan = false;
        dessertGlutenFree = false;
        return this;
    }

    @Override
    public DrinkStep skipDessert() {
        if (currentStep == Step.MAIN_COURSE) {
            commitMainCourse();
            currentStep = Step.DESSERT;
        }
        if (currentStep != Step.DESSERT) throw new IllegalStateException("Cannot skip dessert now");
        dessert = null;
        currentStep = Step.DRINK;
        return this;
    }

    // DrinkStep
    @Override
    public DrinkOption withDrink(String name) {
        if (currentStep == Step.DESSERT) {
            commitDessert();
            currentStep = Step.DRINK;
        }
        if (currentStep != Step.DRINK) throw new IllegalStateException("Must be in drink step");
        drinkName = name;
        drinkVegan = false;
        drinkGlutenFree = false;
        return this;
    }

    @Override
    public MenuBuilder skipDrink() {
        if (currentStep == Step.DESSERT) {
            commitDessert();
            currentStep = Step.DRINK;
        }
        if (currentStep != Step.DRINK) throw new IllegalStateException("Cannot skip drink now");
        drink = null;
        currentStep = Step.DONE;
        return this;
    }

    // Shared vegan/glutenFree
    @Override
    public MenuBuilderImpl vegan() {
        switch (currentStep) {
            case STARTER: starterVegan = true; break;
            case MAIN_COURSE: mainCourseVegan = true; break;
            case DESSERT: dessertVegan = true; break;
            case DRINK: drinkVegan = true; break;
            default: throw new IllegalStateException("Cannot set vegan now");
        }
        return this;
    }

    @Override
    public MenuBuilderImpl glutenFree() {
        switch (currentStep) {
            case STARTER: starterGlutenFree = true; break;
            case MAIN_COURSE: mainCourseGlutenFree = true; break;
            case DESSERT: dessertGlutenFree = true; break;
            case DRINK: drinkGlutenFree = true; break;
            default: throw new IllegalStateException("Cannot set glutenFree now");
        }
        return this;
    }

    // MenuBuilder
    @Override
    public Menu build() {
        if (currentStep == Step.STARTER) { commitStarter(); currentStep = Step.MAIN_COURSE; }
        if (currentStep == Step.MAIN_COURSE) { commitMainCourse(); currentStep = Step.DESSERT; }
        if (currentStep == Step.DESSERT) { commitDessert(); currentStep = Step.DRINK; }
        if (currentStep == Step.DRINK) { commitDrink(); currentStep = Step.DONE; }

        if (mainCourse == null) throw new IllegalStateException("Main course is required");

        return new Menu.Builder()
                .starter(starter)
                .mainCourse(mainCourse)
                .dessert(dessert)
                .drink(drink)
                .build();
    }
}