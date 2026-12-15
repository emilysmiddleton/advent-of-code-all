package esm.aoc.structures.maths;

import esm.aoc.structures.collections.Pair;

public class Quadratic {

    /**
     * 0 = a * x^2 + b * x + c
     *
     * x = (−b ± b * sqrt (b^2 - 4ac)) / 2a
     */
    public static Pair<Double, Double> solve(long a, long b, long c) {
        double part = b * Math.sqrt((b * b) - (4 * a * c));
        return new Pair<>(
            (-b + part) / 2 * a,
            (-b - part) / 2 * a
        );
    }

    public static double solvePositive(long a, long b, long c) {
        final var pair = solve(a, b, c);
        return pair.left() >= 0 ? pair.left() : pair.right();
    }

}
