package esm.aoc.y26.day10;

import java.util.List;
import java.util.Set;

import esm.aoc.structures.grid.Coordinate;

public record RobotState(List<Coordinate> positions, List<Set<Coordinate>> visited, int moves, int weight) {
    public boolean isComplete(Region region) {
        return positions.stream().allMatch(region::isShelter);
    }
}
