package esm.aoc.y26.day09;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import esm.aoc.structures.collections.MultiSet;
import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.structures.grid.Grid;

public class GridBuilder {
    private final Grid<Square> grid;

    public GridBuilder(final CharGrid grid) {
        final Map<Coordinate, Square> squares = new LinkedHashMap<>();
        for (final var coordinate : grid.getCoordinates()) {
            squares.put(coordinate, new Square(coordinate, Trace.parse(grid.get(coordinate))));
        }
        this.grid = new Grid<>(squares);
    }

    public Grid<Square> resolve() {
        registerListeners();
        // Update connections for any known traces
        grid.getMap().values().stream()
            .filter(square -> square.getTrace() != Trace.DAMAGED)
            .forEach(Square::fireListeners);
        // Remove connections round the edge
        grid.getFirstColumn().forEach(s -> s.removeConnection(Direction.LEFT));
        grid.getLastColumn().forEach(s -> s.removeConnection(Direction.RIGHT));
        grid.getFirstRow().forEach(s -> s.removeConnection(Direction.DOWN));
        grid.getLastRow().forEach(s -> s.removeConnection(Direction.UP));
        System.out.println(grid.getMap().size());
        System.out.println(grid.filterByValue(s -> s.getTrace() == Trace.DAMAGED).size());
        return grid;
    }

    private void registerListeners() {
        for (final var position : grid.getCoordinates()) {
            grid.get(position).registerAdjacent(getAdjacent(position));
        }
    }

    private Map<Direction, Square> getAdjacent(final Coordinate position) {
        final Map<Direction, Square> adjacent = new LinkedHashMap<>();
        for (final var direction : Direction.getValues(false)) {
            final var moved = position.move(direction);
            if (grid.contains(moved)) {
                adjacent.put(direction, grid.get(moved));
            }
        }
        return adjacent;
    }

}
