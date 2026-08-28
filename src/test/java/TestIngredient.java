import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestIngredient {

    @Test
    void setsTypeSauce() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Звездный соус", 123.45f);
        assertEquals(IngredientType.SAUCE, ingredient.getType());
    }

    @Test
    void setsNameSauce() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Звездный соус", 123.45f);
        assertEquals(ingredient.name, ingredient.getName());
    }

    @Test
    void setsPriceSauce() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Звездный соус", 123.45f);
        assertEquals(ingredient.price, ingredient.getPrice());
    }


}
