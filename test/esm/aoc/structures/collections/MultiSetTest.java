package esm.aoc.structures.collections;

import java.util.Set;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MultiSetTest {

    @Test
    void test_multiset() {
        final var multiSet = new MultiSet<String>();
        multiSet.addConnected(Set.of("a", "b"));
        multiSet.addConnected(Set.of("c", "d"));
        multiSet.addConnected(Set.of("e"));
        multiSet.addConnected(Set.of("f", "g"));
        multiSet.addConnected(Set.of("a", "f"));
        assertEquals(Set.of(
            Set.of("a", "b", "f", "g"),
            Set.of("c", "d"),
            Set.of("e")
        ), multiSet.getSets());
    }

}