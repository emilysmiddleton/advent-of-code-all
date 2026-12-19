package esm.aoc.y26.day09;

import esm.aoc.structures.collections.MultiSet;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Grid;

public record State(Grid<Square> grid, MultiSet<Coordinate> pools, int poolIndex, boolean isLeaf) {

    @Override
    public String toString() {
        return grid.toString();
    }
}
