package builder;

public interface StarterStep {
    StarterOption withStarter(String name);
    MainCourseStep skipStarter();
}