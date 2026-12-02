package esm.aoc.y26.day01;

import java.util.List;

import esm.aoc.input.InputReader;
import esm.aoc.structures.collections.Counter;

public class MainY26D01 {

    static void main(String[] args) {
        final var input = InputReader.readIntegers("2026/day01.txt");
        System.out.println(solve(input, false));
        System.out.println(solve(input, true));
    }

    private static int solve(final List<Integer> input, boolean ascending) {
        Counter<Integer> counter = new Counter<>(input);
        var sorted = counter.getSortedKeys(ascending);
        return sorted.get(0) * sorted.get(1) * sorted.get(2);
    }
}
