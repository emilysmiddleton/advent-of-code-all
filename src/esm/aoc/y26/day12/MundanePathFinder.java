package esm.aoc.y26.day12;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.structures.tree.DepthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;
import esm.aoc.structures.tree.NextStateFunction;

public class MundanePathFinder {

    public final Set<Path> findPaths(final Room room) {
        return room.getDoors().stream()
            .map(s -> findPaths(s, room))
            .flatMap(Collection::stream)
            .collect(Collectors.toSet());
    }

    private Set<Path> findPaths(final Coordinate start, final Room room) {
        final Set<Path> results = new LinkedHashSet<>();
        final Set<Coordinate> doors = room.getDoors();
        final var function = new NextFunction(room.mundane());
        final var rootState = new State(start, 0);
        final var root = new LazyTreeNode<>(function, rootState);
        final var iterator = new DepthFirstIterator<>(root);
        while (iterator.hasNext()) {
            final var next = iterator.next().state();
            if (!start.equals(next.coordinate) && doors.contains(next.coordinate)) {
                results.add(new Path(start, next.coordinate, next.size));
            }
        }
        return results;
    }

    private static class NextFunction implements NextStateFunction<State> {
        private final Set<Coordinate> seen  = new LinkedHashSet<>();
        private final CharGrid grid;

        private NextFunction(CharGrid charGrid) {
            this.grid = charGrid;
        }

        @Override
        public List<State> apply(final State state) {
            if (seen.contains(state.coordinate)) {
                return Collections.emptyList();
            }
            seen.add(state.coordinate);
            return Direction.getValues(false).stream()
                .map(d -> new State(state.coordinate.move(d), state.size + 1))
                .filter(s -> ".".equals(grid.get(s.coordinate)))
                .toList();
        }
    }

    private record State(Coordinate coordinate, long size) {
    }
}
