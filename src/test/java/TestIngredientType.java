import org.junit.jupiter.api.Test;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TestIngredientType {

    @Test
    void enumHasExactlyTwoValuesInOrder() {
        IngredientType[] values = IngredientType.values();

        assertArrayEquals(new IngredientType[]{IngredientType.SAUCE, IngredientType.FILLING}, values);
    }
}
