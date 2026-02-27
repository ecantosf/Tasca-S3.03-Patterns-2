package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

class MenuTest {

    @Test
    void shouldCreateMenuWithAllComponents() {
        Starter starter = new Starter("Amanida", true, true);
        MainCourse mainCourse = new MainCourse("Filet", false, false, "Guarnició extra");
        Dessert dessert = new Dessert("Mousse", false, false, false);
        Drink drink = new Drink("Vi", true, true);

        Menu menu = new Menu.Builder()
                .starter(starter)
                .mainCourse(mainCourse)
                .dessert(dessert)
                .drink(drink)
                .build();

        assertTrue(menu.getStarter().isPresent());
        assertEquals("Amanida", menu.getStarter().get().getName());
        assertTrue(menu.getStarter().get().isVegan());
        assertTrue(menu.getStarter().get().isGlutenFree());

        assertEquals("Filet", menu.getMainCourse().getName());
        assertEquals("Guarnició extra", menu.getMainCourse().getSupplement().get());

        assertTrue(menu.getDessert().isPresent());
        assertEquals("Mousse", menu.getDessert().get().getName());

        assertTrue(menu.getDrink().isPresent());
        assertEquals("Vi", menu.getDrink().get().getName());
        assertTrue(menu.getDrink().get().isVegan());
    }

    @Test
    void shouldCreateMenuWithoutOptionalComponents() {
        MainCourse mainCourse = new MainCourse("Macarrons", false, false, null);

        Menu menu = new Menu.Builder()
                .mainCourse(mainCourse)
                .build();

        assertTrue(menu.getStarter().isEmpty());
        assertEquals("Macarrons", menu.getMainCourse().getName());
        assertTrue(menu.getDessert().isEmpty());
        assertTrue(menu.getDrink().isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenMainCourseIsMissing() {
        Starter starter = new Starter("Amanida", false, false);

        assertThrows(IllegalStateException.class, () -> {
            new Menu.Builder()
                    .starter(starter)
                    .build();
        });
    }
}
