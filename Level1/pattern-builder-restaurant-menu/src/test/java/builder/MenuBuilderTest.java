package builder;

import model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MenuBuilderTest {

    @Test
    void testExecutiveMenu() {
        Menu menu = MenuBuilderImpl.builder()
                .withStarter("Amanida Mediterrània")
                .vegan()
                .glutenFree()
                .withMainCourse("Filet de Vedella")
                .withSupplement("Guarnició extra")
                .withDessert("Mousse de xocolata")
                .withDrink("Vi Negre")
                .build();

        assertTrue(menu.getStarter().isPresent());
        Starter starter = menu.getStarter().get();
        assertEquals("Amanida Mediterrània", starter.getName());
        assertTrue(starter.isVegan());
        assertTrue(starter.isGlutenFree());

        MainCourse main = menu.getMainCourse();
        assertEquals("Filet de Vedella", main.getName());
        assertFalse(main.isVegan());
        assertFalse(main.isGlutenFree());
        assertTrue(main.getSupplement().isPresent());
        assertEquals("Guarnició extra", main.getSupplement().get());

        assertTrue(menu.getDessert().isPresent());
        Dessert dessert = menu.getDessert().get();
        assertEquals("Mousse de xocolata", dessert.getName());
        assertFalse(dessert.isCoffee());

        assertTrue(menu.getDrink().isPresent());
        Drink drink = menu.getDrink().get();
        assertEquals("Vi Negre", drink.getName());
        assertFalse(drink.isVegan());
        assertFalse(drink.isGlutenFree());
    }

    @Test
    void testKidsMenu() {
        Menu menu = MenuBuilderImpl.builder()
                .skipStarter()
                .withMainCourse("Macarrons amb tomàquet")
                .withDessert("Gelat de Vainilla")
                .withDrink("Suc de taronja")
                .build();

        assertTrue(menu.getStarter().isEmpty());
        assertEquals("Macarrons amb tomàquet", menu.getMainCourse().getName());
        assertTrue(menu.getDessert().isPresent());
        assertEquals("Gelat de Vainilla", menu.getDessert().get().getName());
        assertTrue(menu.getDrink().isPresent());
        assertEquals("Suc de taronja", menu.getDrink().get().getName());
    }

    @Test
    void testHalfMenu() {
        Menu menu = MenuBuilderImpl.builder()
                .skipStarter()
                .withMainCourse("Risotto de bolets")
                .vegan()
                .withCoffee("Espresso")
                .withDrink("Aigua")
                .build();

        assertTrue(menu.getStarter().isEmpty());
        MainCourse main = menu.getMainCourse();
        assertEquals("Risotto de bolets", main.getName());
        assertTrue(main.isVegan());
        assertFalse(main.isGlutenFree());
        assertTrue(main.getSupplement().isEmpty());

        assertTrue(menu.getDessert().isPresent());
        Dessert dessert = menu.getDessert().get();
        assertEquals("Espresso", dessert.getName());
        assertTrue(dessert.isCoffee());

        assertTrue(menu.getDrink().isPresent());
        Drink drink = menu.getDrink().get();
        assertEquals("Aigua", drink.getName());
        assertFalse(drink.isVegan());
        assertFalse(drink.isGlutenFree());
    }

    @Test
    void testMenuWithoutStarterAndDessert() {
        Menu menu = MenuBuilderImpl.builder()
                .skipStarter()
                .withMainCourse("Pollastre a la planxa")
                .skipDessert()
                .withDrink("Cervesa")
                .build();

        assertTrue(menu.getStarter().isEmpty());
        assertEquals("Pollastre a la planxa", menu.getMainCourse().getName());
        assertTrue(menu.getDessert().isEmpty());
        assertTrue(menu.getDrink().isPresent());
        assertEquals("Cervesa", menu.getDrink().get().getName());
    }

    @Test
    void testMenuWithoutDrink() {
        Menu menu = MenuBuilderImpl.builder()
                .withStarter("Amanida")
                .withMainCourse("Peix")
                .withDessert("Pastís")
                .skipDrink()
                .build();

        assertTrue(menu.getStarter().isPresent());
        assertEquals("Amanida", menu.getStarter().get().getName());
        assertEquals("Peix", menu.getMainCourse().getName());
        assertTrue(menu.getDessert().isPresent());
        assertEquals("Pastís", menu.getDessert().get().getName());
        assertTrue(menu.getDrink().isEmpty());
    }
}