package esm.aoc.structures.maths;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FractionTest {

    @Test
    void normalise() {
        final var fraction = new Fraction(100, 25);
        Assertions.assertEquals(4, fraction.top());
        Assertions.assertEquals(1, fraction.bottom());
    }

    @Test
    void add() {
        final var fraction = new Fraction(7, 4);
        final var result = fraction.add(12);
        // 7 / 4 + 12 = 7 / 4 + 48 / 4 = 55 / 4
        Assertions.assertEquals(55, result.top());
        Assertions.assertEquals(4, result.bottom());
    }

    @Test
    void multiply() {
        final var fraction = new Fraction(7, 4);
        final var result = fraction.multiply(12);
        // 7 / 4 * 12 = 84 / 4 = 21
        Assertions.assertEquals(21, result.top());
        Assertions.assertEquals(1, result.bottom());
    }

    @Test
    void divide() {
        final var fraction = new Fraction(7, 4);
        final var result = fraction.divide(12);
        // (7 / 4)  / 12 = 7 / 48
        Assertions.assertEquals(7, result.top());
        Assertions.assertEquals(48, result.bottom());
    }
}