package esm.aoc.y26.day11;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ItemRangeTest {

    @Test
    void addIfLessThan() {
        final var range = new ItemRange(10, 100, 1);
        final var add = range.addIfLessThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(1010, 1049, 1), new ItemRange(50, 100, 1)), add);
    }

    @Test
    void addIfLessThanFlipped() {
        final var range = new ItemRange(100, 10, 1);
        final var add = range.addIfLessThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(100, 50, 1), new ItemRange(1049, 1010, 1)), add);
    }

    @Test
    void addIfMoreThan() {
        final var range = new ItemRange(10, 100, 1);
        final var add = range.addIfMoreThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(10, 50, 1), new ItemRange(1051, 1100, 1)), add);
    }

    @Test
    void addIfMoreThanFlipped() {
        final var range = new ItemRange(100, 10, 1);
        final var add = range.addIfMoreThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(1100, 1051, 1), new ItemRange(50, 10, 1)), add);
    }

    @Test
    void subtractIfLessThan() {
        final var range = new ItemRange(10, 100, 1);
        final var add = range.subtractIfLessThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(990, 951, 1), new ItemRange(50, 100, 1)), add);
    }

    @Test
    void subtractIfLessThanFlipped() {
        final var range = new ItemRange(100, 10, 1);
        final var add = range.subtractIfLessThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(100, 50, 1), new ItemRange(951, 990, 1)), add);
    }

    @Test
    void subtractIfMoreThan() {
        final var range = new ItemRange(10, 100, 1);
        final var add = range.subtractIfMoreThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(10, 50, 1), new ItemRange(949, 900, 1)), add);
    }

    @Test
    void subtractIfMoreThanFlipped() {
        final var range = new ItemRange(100, 10, 1);
        final var add = range.subtractIfMoreThan(1000, 50);
        Assertions.assertEquals(List.of(new ItemRange(900, 949, 1), new ItemRange(50, 10, 1)), add);
    }

    @Test
    void addNoOverflow() {
        final var range = new ItemRange(100, Long.MAX_VALUE, 1);
        final var add = range.add(1000);
        Assertions.assertEquals(new ItemRange(1100, Long.MAX_VALUE, 1), add);
    }

    @Test
    void subtractNoOverflow() {
        final var range = new ItemRange(100, Long.MAX_VALUE, 1);
        final var add = range.subtract(-1000);
        Assertions.assertEquals(new ItemRange(-1100, Long.MIN_VALUE, 1), add);
    }
}