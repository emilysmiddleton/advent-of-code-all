package esm.aoc.y26.day06;

import java.util.List;
import java.util.function.Function;

import esm.aoc.input.InputReader;
import esm.aoc.structures.grid.Coordinate;

public class MainY26D06 {

    private static final List<Coordinate> REQUIRED = List.of(
        new Coordinate(47,30),
        new Coordinate(29,59),
        new Coordinate(56,35)
    );

    static void main(String[] args) {
        final List<List<String>> input = InputReader.readSeparated("2026/day06.txt", "-|,");
        final InstructionSet instructions = new InstructionSet();
        input.forEach(instructions::add);
        System.out.println(part1(instructions));
        System.out.println(part2(instructions));
    }

    private static String part1(final InstructionSet instructionSet) {
        final var grid = LightGrid.build(instructionSet);
        return grid.getMiddle();
    }

    private static Coordinate part2(final InstructionSet instructionSet) {
        final var grid = LightGrid.build(instructionSet);
        final int max = grid.getMax();
        final List<Coordinate> points = List.of(grid.get("1"), grid.get("2"), grid.get("3"));
        final var target = grid.get("2026");
        for (final var function : getPermutations(max)) {
            final var newPoints = points.stream().map(function).toList();
            final var shift = newPoints.getFirst().getDiff(REQUIRED.getFirst());
            final var shifted = newPoints.stream().map(c -> c.add(shift)).toList();
            if (shifted.equals(REQUIRED)) {
                return function.apply(target).add(shift);
            }
        }
        throw new IllegalStateException();
    }

    private static List<Function<Coordinate, Coordinate>> getPermutations(final int max) {
        return List.of(
            c -> new Coordinate(c.x(), max - c.y()),          // Horizontal flip
            c -> new Coordinate(max - c.x(), c.y()),          // Vertical flip
            c -> new Coordinate(c.y(), max - c.x()),          // 90 degree clockwise
            c -> new Coordinate(max - c.y(), c.x()),          // 90 degree anti-clockwise
            c -> new Coordinate(max - c.x(), max - c.y()), // 180 degree
            c -> new Coordinate(c.y(), c.x()),                   // Diagonal flip
            c -> new Coordinate(max - c.y(), max - c.x())  // Diagonal flip
        );
    }

}
