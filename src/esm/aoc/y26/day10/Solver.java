package esm.aoc.y26.day10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.tree.DepthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;
import esm.aoc.utils.Utils;

public class Solver {

    private final Region region;
    private final Map<Coordinate, List<Coordinate>> shortestPaths = new LinkedHashMap<>();

    public Solver(final Region region) {
        this.region = region;
    }

    public long solveSingle() {
        for (final var shelter : region.getShelters()) {
            getShortestPaths(region, shelter);
        }
        final var minPaths = region.getRobotStartPositions().stream()
            .map(c -> shortestPaths.get(c).size() - 1)
            .toList();
        return Utils.sum(minPaths);
    }

    public long solveMultiple() {
        RobotState solution = null;
        int cap = 0;
        while (solution == null) {
            cap += 100;
            solution = solveMultiple(cap);
        }
        return solution.moves();
    }

    private RobotState solveMultiple(final int cap) {
        System.out.println(cap);
        final var startingPositions = region.getRobotStartPositions();
        final var rootState = getRootState(startingPositions);
        final var function = new MultiRobotMoveFunction(region, shortestPaths, cap);
        return solve(region, rootState, function);
    }

    private static RobotState solve(final Region region, final RobotState rootState, final Function<RobotState, List<RobotState>> function) {
        final var rootNode = new LazyTreeNode<>(function, rootState, false);
        final var iterator = new DepthFirstIterator<>(rootNode);
        int min = Integer.MAX_VALUE;
        RobotState best = null;
        while (iterator.hasNext()) {
            final var next = iterator.next().state();
            if (next.isComplete(region) && next.moves() < min) {
                min = next.moves();
                best = next;
            }
        }
        return best;
    }

    /**
     * Calculate the shortest path from every position in the region to the shelter.
     */
    private void getShortestPaths(final Region region, final Coordinate shelter) {
        final var rootState = new PathState(Collections.singletonList(shelter));
        final var function = new MoveFunction(region);
        final var rootNode = new LazyTreeNode<>(function, rootState);
        final var iterator = new DepthFirstIterator<>(rootNode);
        while (iterator.hasNext()) {
            final var next = iterator.next().state();
            shortestPaths.put(next.path().getLast(), next.path());
        }
    }

    private RobotState getRootState(final List<Coordinate> startingPositions) {
        return new RobotState(
            startingPositions,
            startingPositions.stream().map(Collections::singleton).toList(),
            0,
            0
        );
    }

}
