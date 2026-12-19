package esm.aoc.y26.day09;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.structures.grid.Grid;
import esm.aoc.structures.tree.DepthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;
import esm.aoc.structures.tree.NextStateFunction;

public class TraceEnumerator {

    public static Set<Map<Coordinate, Trace>> findOptions(final Grid<Square> grid, final Set<Coordinate> damaged) {
        final var rootState = new State(null, null, new LinkedHashMap<>());
        final var function = new NextTraceFunction(grid, new ArrayList<>(damaged));
        final var root = new LazyTreeNode<>(function, rootState);
        final var iterator = new DepthFirstIterator<>(root);
        final Set<Map<Coordinate, Trace>> possibilities = new LinkedHashSet<>();
        while (iterator.hasNext()) {
            final var state = iterator.next().state();
            if (state.assigned.size() == damaged.size()) {
                possibilities.add(state.assigned);
            }
        }
        if (possibilities.isEmpty()) {
            throw new IllegalStateException();
        }
        return possibilities;
    }

    private record State(Coordinate coordinate, Trace trace, Map<Coordinate, Trace> assigned) {
    }

    private record NextTraceFunction(Grid<Square> originalGrid, List<Coordinate> toAssign) implements NextStateFunction<State> {
            private NextTraceFunction(final Grid<Square> originalGrid, final List<Coordinate> toAssign) {
                this.originalGrid = originalGrid;
                this.toAssign = new ArrayList<>(toAssign);
                this.toAssign.sort(Coordinate.X_THEN_Y);
            }

            @Override
            public List<State> apply(State state) {
                final Coordinate next = nextCoordinate(state);
                if (next == null) {
                    return Collections.emptyList();
                }
                final List<State> nextStates = new ArrayList<>();
                final Map<Coordinate, Trace> assigned = state.assigned;
                final Square square = originalGrid.get(next);
                for (var trace : square.getPossibleTraces()) {
                    if (canConnect(trace, next, assigned)) {
                        nextStates.add(nextState(next, trace, assigned));
                    }
                }
                return nextStates;
            }

            private boolean canConnect(final Trace first, final Coordinate coordinate, final Map<Coordinate, Trace> assigned) {
                for (final var direction : Direction.getValues(false)) {
                    final var adjacentCoordinate = coordinate.move(direction);
                    if (!originalGrid.contains(adjacentCoordinate)) {
                        continue;
                    }
                    final var existingValue = Optional.ofNullable(assigned.get(adjacentCoordinate)).orElse(originalGrid.get(adjacentCoordinate).getTrace());
                    if (!canConnect(first, existingValue, direction)) {
                        return false;
                    }
                }
                return true;
            }

            private boolean canConnect(final Trace first, final Trace second, final Direction direction) {
                final boolean traceConnects = first.getConnections().contains(direction);
                final boolean adjacentConnects = second.getConnections().contains(direction.opposite());
                return first == Trace.DAMAGED || second == Trace.DAMAGED ||
                    (traceConnects && adjacentConnects) ||
                    (!traceConnects && !adjacentConnects);
            }

            private State nextState(final Coordinate next, final Trace trace, final Map<Coordinate, Trace> assigned) {
                final Map<Coordinate, Trace> newMap = new LinkedHashMap<>(assigned);
                newMap.put(next, trace);
                return new State(next, trace, newMap);
            }

            private Coordinate nextCoordinate(final State state) {
                if (state.coordinate == null) {
                    return toAssign.getFirst();
                }
                int currentIndex = toAssign.indexOf(state.coordinate);
                return currentIndex == toAssign.size() - 1 ? null : toAssign.get(currentIndex + 1);
            }

        }

}
