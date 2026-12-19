package esm.aoc.y26.day09;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import esm.aoc.structures.collections.MultiSet;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Grid;
import esm.aoc.structures.tree.DepthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;

public class LoopBuilder {

    private final Grid<Square> grid;
    private final MultiSet<Coordinate> damagedConnections;
    private final MultiSet<Coordinate> undamagedConnections;

    public LoopBuilder(Grid<Square> grid) {
        this.grid = grid;
        damagedConnections = buildConnections(grid, true);
        undamagedConnections = buildConnections(grid, false);
    }

    public Grid<Square> resolveSingleLoop() {
        final var rootState = new State(grid, undamagedConnections, -1, false);
        final var function = new NextTracesFunction(damagedConnections);
        final var root = new LazyTreeNode<>(function, rootState);
        final var iterator = new DepthFirstIterator<>(root);
        final Set<Grid<Square>> possibleGrids = new LinkedHashSet<>();
        while (iterator.hasNext()) {
            final var next = iterator.next().state();
            if (next.isLeaf()) {
                possibleGrids.add(next.grid());
            }
        }
        final Set<Grid<Square>> answers = new LinkedHashSet<>();
        for (final var fullGrid : possibleGrids) {
            final var loops = buildConnections(fullGrid, false);
            if (loops.getSets().size() == 1) {
                answers.add(fullGrid);
            }
        }
        if (answers.size() != 1) {
            throw new IllegalStateException();
        }
        return answers.iterator().next();
    }

    private static MultiSet<Coordinate> buildConnections(final Grid<Square> grid, final boolean damaged) {
        final MultiSet<Coordinate> multiSet = new MultiSet<>();
        for (final var coordinate : grid.getCoordinates()) {
            final var square = grid.get(coordinate);
            if (square.getTrace() == Trace.OBSTRUCTION) {
                continue;
            }
            final Set<Coordinate> connected = new LinkedHashSet<>();
            if (damaged && square.getTrace() == Trace.DAMAGED) {
                connected.add(coordinate);
                grid.getAdjacent(coordinate, false).entrySet()
                    .stream()
                    .filter(e -> e.getValue().getTrace() == Trace.DAMAGED)
                    .map(Map.Entry::getKey)
                    .forEach(connected::add);
            }
            if (!damaged && square.getTrace() != Trace.DAMAGED) {
                connected.add(coordinate);
                square.getRequiredConnections().stream()
                    .map(coordinate::move)
                    .filter(c -> grid.get(c).getTrace() != Trace.DAMAGED)
                    .forEach(connected::add);
            }
            multiSet.addConnected(connected);
        }
        return multiSet;
    }

}
