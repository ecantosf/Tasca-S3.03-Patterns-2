package bubbletea;

import bubbletea.bases.LatteBase;
import bubbletea.decorators.Flavor;
import bubbletea.decorators.Sugar;
import bubbletea.decorators.Tapioca;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BubbleTeaTest{

    @Test
    public void testLatteWithMultipleDecorators() {
        BubbleTea tea = new LatteBase();
        tea = new Tapioca(tea);
        tea = new Sugar(tea);
        tea = new Flavor(tea, "Strawberry");
        tea = new Flavor(tea, "Mango");

        String expectedDescription = "🥛 Latte Bubble Tea + 🥥 Tapioca + 🍬 Sugar + Flavor: Strawberry + Flavor: Mango";
        assertEquals(expectedDescription, tea.getDescription());

        double expectedCost = 3.50 + 0.50 + 0.30 + 0.60 + 0.60;
        assertEquals(expectedCost, tea.getCost(), 0.001);
    }
}
