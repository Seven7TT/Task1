import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

public class TestBurger {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient sauce;

    @Mock
    private Ingredient filling;

    private Burger burger;

    @BeforeEach
    void setUp(){
        burger = new Burger();
    }

    @Test
    @DisplayName("Получаем булку")
    public void setBuns(){
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    @DisplayName("Добавление ингредиента")
    public void addIngredient() {
        burger.addIngredient(sauce);
        assertEquals(1, burger.ingredients.size());
        assertEquals(sauce, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Удаление ингредиента")
    public void removeIngredient(){
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertEquals(filling, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Перемещение ингредиента")
    public void moveIngredient(){
        Ingredient third = mock(Ingredient.class);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(third);

        burger.moveIngredient(0,2);

        assertEquals(filling, burger.ingredients.get(0));
        assertEquals(third, burger.ingredients.get(1));
        assertEquals(sauce, burger.ingredients.get(2));
    }

    @Test
    @DisplayName("Получаем цену булочки с ингредиентами")
    public void getPriceBurger(){
        when(bun.getPrice()).thenReturn(100.0f);
        when(sauce.getPrice()).thenReturn(25.0f);
        when(filling.getPrice()).thenReturn(22.0f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        float expexted = 100.0f * 2 + 25.0f + 22.0f;
        assertEquals(expexted, burger.getPrice());

    }

    @Test
    @DisplayName("Получаем чек с информацией о бургере")
    public void getReceipt(){
        when(bun.getName()).thenReturn("Кометная булка");
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("Звездный соус");
        when(sauce.getPrice()).thenReturn(50f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("Кометная булка"));
        assertTrue(receipt.contains("sauce Звездный соус"));
        assertTrue(receipt.contains("Price: 250"));
    }

}
