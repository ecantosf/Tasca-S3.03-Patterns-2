package builder;

public interface MainCourseOption extends DessertStep {
    MainCourseOption withSupplement(String supplement);
    MainCourseOption vegan();
    MainCourseOption glutenFree();
}