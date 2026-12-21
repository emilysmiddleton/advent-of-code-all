package esm.aoc.y26.day10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import esm.aoc.structures.collections.Utils;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.structures.tree.NextStateFunction;

public class MultiRobotMoveFunction implements NextStateFunction<RobotState> {

    private final Map<Coordinate, List<Coordinate>> shortestPaths;
    private final Map<List<Coordinate>, Integer> seen = new LinkedHashMap<>();
    private final Region region;
    private int bestSolution = Integer.MAX_VALUE;
    private int iterations = 0;
    private int cap;

    public MultiRobotMoveFunction(final Region region, final Map<Coordinate, List<Coordinate>> shortestPaths, final int cap) {
        this.region = region;
        this.shortestPaths = shortestPaths;
        this.cap = cap;
    }

    @Override
    public List<RobotState> apply(RobotState robotState) {
        final var positions = robotState.positions();
        if (seen.containsKey(positions) && seen.get(positions) <= robotState.moves()) {
            return Collections.emptyList();
        }
        seen.put(positions, robotState.moves());
        // Can we possibly do better than current?
        // Need to work out the best case scenario (all robots go directly on shortest path),
        // and add that to the number of moves we've already tried.
        final var minMovesRemaining = robotState.positions().stream()
            .mapToInt(c -> shortestPaths.get(c).size())
            .max().orElseThrow() - 1;
        if (robotState.moves() + minMovesRemaining >= Math.min(bestSolution, cap)) {
            return Collections.emptyList();
        }
        iterations++;
        if (robotState.isComplete(region)) {
            System.out.println("Found " + robotState.moves() + " in " + iterations);
            bestSolution = Math.min(bestSolution, robotState.moves());
            return Collections.emptyList();
        }
        return Direction.getValues(false)
            .stream()
            .map(d -> nextState(robotState, d))
            // Filter out where we haven't actually moved.
            .filter(s -> !s.positions().equals(robotState.positions()))
            // Filter out returning to a previous position
            .filter(s -> !seen.containsKey(s.positions()) || seen.get(s.positions()) > s.moves())
            // Explore the most likely options first.
            .sorted(Comparator.comparing(RobotState::weight))
            .toList();
    }

    private int getWeight(final RobotState robotState, final List<Coordinate> newPositions) {
        int score = 0;
        for (int i = 0; i < robotState.positions().size(); i++) {
            final var newPosition = newPositions.get(i);
            score += shortestPaths.get(newPosition).size();
        }
        return score;
    }

    private RobotState nextState(final RobotState state, final Direction direction) {
        final List<Coordinate> newPositions = new ArrayList<>();
        final List<Set<Coordinate>> newVisited = new ArrayList<>();
        for (int i = 0; i < state.positions().size(); i++) {
            final var move = move(state.positions().get(i), direction);
            newPositions.add(move);
            newVisited.add(Utils.addAndCopySet(state.visited().get(i), move));
        }
        final int weight = getWeight(state, newPositions);
        return new RobotState(newPositions, newVisited, state.moves() + 1, weight);
    }

    private Coordinate move(final Coordinate start, final Direction direction) {
        final var next = start.move(direction);
        // If it's a legal move, make it. Otherwise, we've hit a wall and stay still.
        return region.getMoves(start).contains(next) ? next : start;
    }
}

