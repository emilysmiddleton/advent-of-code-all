package esm.aoc.y26.day10;

import java.util.List;

import esm.aoc.input.InputMapper;
import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.tree.DepthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;

import static esm.aoc.input.InputReader.readGroups;

public class MainY26D10 {

    static void main(String[] args) {
        final List<CharGrid> grids = readGroups("2026/day10.txt", InputMapper::readCharGrid);
        long total = 1;
        for (final var grid : grids) {
            long subtotal = 0;
            final var region = new Region(grid);
            for (final var entry : region.getGrids().entrySet()) {
                subtotal += solve(region, entry.getValue(), entry.getKey());
            }
            System.out.println(subtotal);
            total = total * subtotal;
        }
        System.out.println(total);
    }

    private static int solve(final Region region, final CharGrid grid, final Coordinate start) {
        System.out.println("Solving region");
        System.out.println(grid);
        final var rootState = new State(start, 0);
        final var function = new MoveFunction(region);
        final var rootNode = new LazyTreeNode<>(function, rootState);
        final var iterator = new DepthFirstIterator<>(rootNode);
        int min = Integer.MAX_VALUE;
        while (iterator.hasNext()) {
            final var next = iterator.next().state();
            if (next.isComplete(region) && next.moves() < min) {
                min = next.moves();
                System.out.println(min);
            }
        }
        System.out.println(min);
        return min;
    }

}
