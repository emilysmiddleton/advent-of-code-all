package esm.aoc.y26.day10;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;

public class Region {

    private final CharGrid grid;
    private final Map<Coordinate, CharGrid> grids = new LinkedHashMap<>();

    public Region(final CharGrid grid) {
        this.grid = grid;
        long subregionStart = grid.getMinX();
        for (long x = grid.getMinX() + 1; x <= grid.getMaxX(); x++) {
            final boolean isDivider = grid.getColumn(x).stream().allMatch(c -> "#".equals(grid.get(c)));
            if (isDivider) {
                final CharGrid newGrid = getSubGrid(grid, subregionStart, x);
                final Set<Coordinate> robots = newGrid.filterByValue("@"::equals);
                if (robots.size() != 1) {
                    throw new IllegalStateException();
                }
                grids.put(robots.iterator().next(), newGrid);
                subregionStart = x;
            };
        }
        System.out.println(grids);
    }

    public Map<Coordinate, CharGrid> getGrids() {
        return grids;
    }

    private CharGrid getSubGrid(final CharGrid grid, final long from, final long to) {
        final CharGrid newGrid = new CharGrid();
        grid.filterByKey(c -> c.x() >= from && c.x() <= to)
            .forEach(c -> newGrid.put(c, grid.get(c)));
        return newGrid;
    }

    public boolean isShelter(final Coordinate coordinate) {
        return "S".equals(grid.get(coordinate));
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
}
