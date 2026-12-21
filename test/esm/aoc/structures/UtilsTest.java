package esm.aoc.structures;

import esm.aoc.structures.collections.Utils;

import java.util.Collections;
import java.util.List;

import jdk.jshell.execution.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class UtilsTest {

    @Test
    void testRemoveFirst() {
        final var things = List.of(1, 2, 3, 4);
        final var sublist = Utils.removeFirst(things);
        assertEquals(List.of(2, 3, 4), sublist);
    }

    @Test
    void testExpand() {
        final List<List<String>> list = List.of(List.of("a", "b", "c"), List.of("d", "e"));

         final List<List<String>> expanded = Utils.expandAll(list, List.of("f", "g"));

         final List<List<String>> expected = List.of(
             List.of("a", "b", "c", "f"),
             List.of("d", "e", "f"),
             List.of("a", "b", "c", "g"),
             List.of("d", "e", "g")
         );
        assertEquals(expected, expanded);
    }

    @Test
    void testExpandEmpty() {
        final List<List<String>> expanded = Utils.expandAll(Collections.emptyList(), List.of("f", "g"));

        final List<List<String>> expected = List.of(
            List.of("f"),
            List.of("g")
        );
        assertEquals(expected, expanded);
    }

}