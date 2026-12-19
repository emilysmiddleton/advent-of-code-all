package esm.aoc.y26.day10;

import esm.aoc.structures.grid.Coordinate;

public record State(Coordinate robot, int moves) {

    public boolean isComplete(final Region region) {
        return region.isShelter(robot);
    }
}
