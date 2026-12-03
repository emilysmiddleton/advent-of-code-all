package esm.aoc.y26.day03;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import esm.aoc.input.InputReader;
import esm.aoc.structures.collections.Counter;
import esm.aoc.structures.combinations.Combinations;
import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.y26.day02.Colour;

public class MainY26D03 {

    static void main(String[] args) {
        final CharGrid grid = InputReader.readCharGrid("2026/day03.txt");
        System.out.println(solve(grid, part1(grid.getMaxX())));
        System.out.println(solve(grid, part2(grid.getMaxX())));
    }

    private static int solve(final CharGrid grid, final Set<Square> squares) {
        int count = 0;
        final Set<Coordinate> trees = grid.filterByValue("#"::equals);
        for (Coordinate bottomLeft : grid.getCoordinates()) {
            for (final var square : squares) {
                final var toCheck = square.move(bottomLeft).getCorners();
                if (trees.containsAll(toCheck)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static Set<Square> part1(final long width) {
        final Set<Square> squares = new LinkedHashSet<>();
        for (int squareSize = 1; squareSize <= width; squareSize++) {
            squares.add(new Square(squareSize));
        }
        return squares;
    }

    private static Set<Square> part2(final long width) {
        final Set<Square> squares = new LinkedHashSet<>();
        for (int squareSize = 1; squareSize <= width; squareSize++) {
            Square square = new Square(squareSize);
            squares.add(square);
            for (int i = 1; i < squareSize; i++) {
                square = square.rotate();
                squares.add(square);
            }
        }
        return squares;
    }

}
