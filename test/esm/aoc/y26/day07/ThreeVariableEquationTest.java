package esm.aoc.y26.day07;

import java.util.List;

import esm.aoc.structures.maths.Fraction;
import org.junit.jupiter.api.Test;

import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.*;

class ThreeVariableEquationTest {

    @Test
    void resolve_aMatches() {
        final var equation = new ThreeVariableEquation(2, "a", 5, "b", 7, "c", 10);
        final var variable = new ResolvedVariable("a", new Fraction(4, 9));
        final var equations = new ConvertedEquations(singletonList(variable), emptyList(), singletonList(equation));
        final var resolver = new Resolver(equations);
        resolver.resolveSimple();
        // 2a = 5b + 7c + 10
        // 5b = 2a - 7c - 10
        // 45b = 18a - 63c - 90
        // 45b = -63c + (18 * 4 / 9) - 90
        // 45b = -63c -82
        assertEquals(List.of(new TwoVariableEquation(45, "b", -63, "c", -82)), resolver.getUnresolvedTwo());
        assertEquals(emptyList(), resolver.getUnresolvedThree());
    }

    @Test
    void resolve_bMatches() {
        final var equation = new ThreeVariableEquation(2, "a", 5, "b", 7, "c", 10);
        final var variable = new ResolvedVariable("b", new Fraction(4, 9));
        final var equations = new ConvertedEquations(singletonList(variable), emptyList(), singletonList(equation));
        final var resolver = new Resolver(equations);
        resolver.resolveSimple();
        // 2a = 5b + 7c + 10
        // 18a = 45b + 63c + 90
        // 18a = 63c + 90 + (45 * 4 / 9)
        // 18a = 63c + 110
        assertEquals(List.of(new TwoVariableEquation(18, "a", 63, "c", 110)), resolver.getUnresolvedTwo());
        assertEquals(emptyList(), resolver.getUnresolvedThree());
    }

    @Test
    void resolve_cMatches() {
        final var equation = new ThreeVariableEquation(2, "a", 5, "b", 7, "c", 10);
        final var variable = new ResolvedVariable("c", new Fraction(4, 9));
        final var equations = new ConvertedEquations(singletonList(variable), emptyList(), singletonList(equation));
        final var resolver = new Resolver(equations);
        resolver.resolveSimple();
        // 2a = 5b + 7c + 10
        // 18a = 45b + 63c + 90
        // 18a = 45b + (63 * 4 / 9) + 90
        // 18a = 45b + 118
        assertEquals(List.of(new TwoVariableEquation(18, "a", 45, "b", 118)), resolver.getUnresolvedTwo());
        assertEquals(emptyList(), resolver.getUnresolvedThree());
    }

    @Test
    void eliminate() {
    }
}