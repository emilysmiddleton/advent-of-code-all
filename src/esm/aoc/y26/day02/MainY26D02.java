package esm.aoc.y26.day02;

import java.util.ArrayList;
import java.util.List;

import esm.aoc.input.InputReader;
import esm.aoc.structures.collections.Counter;
import esm.aoc.structures.combinations.Combinations;

public class MainY26D02 {

    static void main(String[] args) {
        final List<Colour> colours = InputReader.readSeparated("2026/day02.txt", "")
                .getFirst().stream().map(Colour::parse).toList();
        System.out.println(solve(colours));
        System.out.println(solve2(colours));
    }

    private static long solve(final List<Colour> input) {
        Colour current = Colour.RED;
        long distance = 0;
        for (final var waypoint : input) {
            distance += current.getDistance(waypoint);
            current = waypoint;
        }
        return distance;
    }

    private static long solve2(final List<Colour> input) {
        final int size = Colour.values().length;
        Counter<Colour> counts = new Counter<>();
        input.forEach(counts::add);
        counts.add(Colour.RED); // starts at red
        long distance = 0;
        for (final var colour: counts.getKeys()) {
            distance += (counts.getCount(colour) - 1) * size;
        }
        var sorted = new ArrayList<>(counts.getKeys().stream().sorted().toList().reversed());
        sorted.remove(Colour.RED);
        sorted.addFirst(Colour.RED);
        for (final var pair : Combinations.getPairs(sorted)) {
            distance += pair.left().getDistance(pair.right());
        }
        System.out.println(sorted);
        return distance;
    }

}
