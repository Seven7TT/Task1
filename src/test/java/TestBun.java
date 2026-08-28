import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Bun;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestBun {

    public static Stream<Arguments> dataForTest() {
        return Stream.of(
                Arguments.of("Галактическая булка", 1000.0f),
                Arguments.of("Булка неизвестности", 1333.3f),
                Arguments.of("Булка бесконечности", 1001.1f),
                Arguments.of("Земная булка", 500.0f)
        );
    }

    @ParameterizedTest
    @MethodSource("dataForTest")
    public void paramTest(String name, float price) {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
        assertEquals(price, bun.getPrice());
    }

    @Test
    @DisplayName("Название булки, равное null, не приводит к исключению")
    public void nullNameIsAllowed() {
        Bun bun = new Bun(null, 10f);
        assertEquals(null, bun.getName());
    }

    @Test
    @DisplayName("Отрицательная цена сохраняется без изменений")
    public void negativePriceIsStoredAsIs() {
        Bun bun = new Bun("broken bun", -50f);

        assertEquals(-50f, bun.getPrice());
    }
}

