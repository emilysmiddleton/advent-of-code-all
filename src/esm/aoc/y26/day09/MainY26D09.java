package esm.aoc.y26.day09;

import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Grid;

import static esm.aoc.input.InputReader.readCharGrid;

public class MainY26D09 {

    private static final long ADD = 100_000_000_000_000L;

    static void main(String[] args) {
        final CharGrid grid = readCharGrid("2026/day09.txt");
        final GridBuilder builder = new GridBuilder(grid);
        final Grid<Square> resolved = builder.resolve();
        System.out.println(resolved);
        System.out.println(sum(resolved));
        final LoopBuilder loopBuilder = new LoopBuilder(resolved);
        final var start = System.currentTimeMillis();
        final Grid<Square> loop = loopBuilder.resolveSingleLoop();
        System.out.println(loop);
        System.out.println(sum(loop));
        final var stop = System.currentTimeMillis();
        System.out.println(stop - start);
    }

    private static long sum(final Grid<Square> grid) {
        long sum = 0;
        final long topEdge = grid.getMaxY();
        for (final Coordinate c : grid.getCoordinates()) {
            final Trace trace = grid.get(c).getTrace();
            final int value = getValue(trace);
            long factor = getFactor(topEdge, c);
            sum += value * factor;
        }
        return sum;
    }

    private static long getFactor(final long topEdge, final Coordinate coordinate) {
        return 1 + (topEdge - coordinate.y()) + (1000 * coordinate.x());
    }

    private static int getValue(final Trace trace) {
        return switch (trace) {
            case VERTICAL -> 2;
            case HORIZONAL -> 3;
            case TOP_LEFT -> 5;
            case TOP_RIGHT -> 7;
            case BOTTOM_LEFT -> 11;
            case BOTTOM_RIGHT -> 13;
            default -> 0;
        };
    }


}
