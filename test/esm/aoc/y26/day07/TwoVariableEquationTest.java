package esm.aoc.y26.day07;

import java.util.Collections;
import java.util.List;

import esm.aoc.structures.maths.Fraction;
import org.junit.jupiter.api.Test;

import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.*;

class TwoVariableEquationTest {

    @Test
    void resolve_aMatches() {
        final var equation = new TwoVariableEquation(2, "a", 5, "b", 7);
        final var variable = new ResolvedVariable("a", new Fraction(4, 9));
        final var equations = new ConvertedEquations(singletonList(variable), singletonList(equation), emptyList());
        final var resolver = new Resolver(equations);
        resolver.resolveSimple();
        // 2a = 5b + 7
        // 8 / 9 = 5b + 7
        // 5b = 8 / 9 - 7 = 8 / 9 - 63 / 9 = -55 / 9
        assertEquals(new Fraction(-55, 45), resolver.getValue("b"));
    }

    @Test
    void resolve_bMatches() {
        final var equation = new TwoVariableEquation(2, "a", 5, "b", 7);
        final var variable = new ResolvedVariable("b", new Fraction(4, 9));
        final var equations = new ConvertedEquations(singletonList(variable), singletonList(equation), emptyList());
        final var resolver = new Resolver(equations);
        resolver.resolveSimple();
        // 2a = 5b + 7
        // 2a = 20 / 9 + 7 = 20 / 9 + 63 / 9 = 83 / 9
        assertEquals(new Fraction(83, 18), resolver.getValue("a"));
    }

    @Test
    void eliminate_aMatches() {
        final var equation1 = new TwoVariableEquation(2, "a", 5, "b", 7);
        final var equation2 = new TwoVariableEquation(7, "a", 12, "c", -6);
        final var equations = new ConvertedEquations(emptyList(), singletonList(equation1), emptyList());
        final var resolver = new Resolver(equations);
        equation1.eliminate(resolver, equation2);
        // 2a = 5b + 7
        // 7a = 12c - 6
        // 2 * ((12c - 6) / 7) = 5b + 7
        // 24c - 12 = 35b + 49
        // 24c = 35b + 61
        assertEquals(List.of(new TwoVariableEquation(24, "c", 35, "b", 61)), resolver.getUnresolvedTwo());
    }

    @Test
    void eliminate_bMatches() {
        final var equation1 = new TwoVariableEquation(2, "a", 5, "b", 7);
        final var equation2 = new TwoVariableEquation(7, "b", 12, "c", -6);
        final var equations = new ConvertedEquations(emptyList(), singletonList(equation1), emptyList());
        final var resolver = new Resolver(equations);
        equation1.eliminate(resolver, equation2);
        // 2a = 5b + 7
        // 7b = 12c - 6
        // 2a = 5 * ((12c - 6) / 7) + 7
        // 14a = 60c - 30 + 49
        // 14a = 60c + 19
        assertEquals(List.of(new TwoVariableEquation(14, "a", 60, "c", 19)), resolver.getUnresolvedTwo());
    }

}