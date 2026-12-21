package esm.aoc.y26.day10;

import java.util.List;
import java.util.Set;

import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;

public class Region {

    private final CharGrid grid;
    private final List<Coordinate> robotStartPositions;

    public Region(final CharGrid grid) {
        this.grid = grid;
        robotStartPositions = List.copyOf(grid.filterByValue("@"::equals));
        robotStartPositions.forEach(c -> grid.put(c, "."));
    }

    public boolean isShelter(final Coordinate coordinate) {
        return "S".equals(grid.get(coordinate));
    }

    public Set<Coordinate> getShelters() {
        return grid.filterByValue("S"::equals);
    }

    public boolean isPath(final Coordinate coordinate) {
        return ".".equals(grid.get(coordinate));
    }

    public List<Coordinate> getMoves(final Coordinate coordinate) {
        return Direction.getValues(false)
            .stream()
            .map(coordinate::move)
            .filter(c -> isPath(c) || isShelter(c))
            .toList();
    }

    @Override
    public String toString() {
        return grid.toString();
    }

    public List<Coordinate> getRobotStartPositions() {
        return robotStartPositions;
    }
}
