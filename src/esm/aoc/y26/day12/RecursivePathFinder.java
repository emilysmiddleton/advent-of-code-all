package esm.aoc.y26.day12;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.structures.collections.Multimap;
import esm.aoc.structures.collections.Pair;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.structures.tree.DepthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;
import esm.aoc.structures.tree.NextStateFunction;

public class RecursivePathFinder {

    private final Rooms rooms;
    private final Map<String, Paths> previousDepth;
    private final long edge;
    private final long depthWidth;

    public RecursivePathFinder(final Rooms rooms, final int depth) {
        this.rooms = rooms;
        this.previousDepth = rooms.getExpandedAtDepth(depth - 1);
        this.depthWidth = (long) Math.pow(rooms.getWidth(), depth);
        this.edge = (depthWidth * rooms.getWidth()) - 1;
    }

    public Map<String, Paths> expand() {
        final Map<String, Paths> result = new LinkedHashMap<>();
        for (final var room : rooms.getRooms().values()) {
            final var paths = expandRoom(room);
            final var throughPaths = findThroughPaths(paths);
            result.put(room.name(), throughPaths);
        }
        return result;
    }

    private Paths expandRoom(final Room room) {
        final Paths paths = new Paths();
        final var grid = room.recursive();
        for (final var coordinate : grid.getCoordinates()) {
            final String roomName = grid.get(coordinate);
            final var roomPaths = previousDepth.get(roomName);
            final Set<Path> mapped = mapToNewPosition(roomPaths, coordinate);
            paths.addAll(mapped);
        }
        return paths;
    }

    private Set<Path> mapToNewPosition(final Paths previous, final Coordinate coordinate) {
        return previous.getPaths().stream()
            .map(path -> mapToNewPosition(path, coordinate))
            .collect(Collectors.toSet());
    }

    private Path mapToNewPosition(final Path path, final Coordinate coordinate) {
        final long xShift = coordinate.x() * depthWidth;
        final long yShift = coordinate.y() * depthWidth;
        return new Path(
            new Coordinate(path.from().x() + xShift, path.from().y() + yShift),
            new Coordinate(path.to().x() + xShift, path.to().y() + yShift),
            path.size()
        );
    }

    private Paths findThroughPaths(final Paths paths) {
        final var result = new Paths();
        paths.getPaths().stream()
            .filter(p -> isEdge(p.from()))
            .map(p -> findThroughPaths(p.from(), paths))
            .forEach(result::addAll);
        return result;
    }

    private Set<Path> findThroughPaths(final Coordinate start, final Paths paths) {
        final Set<Path> results = new LinkedHashSet<>();
        final var function = new NextFunction(paths);
        final var rootState = new State(start, true, 0);
        final var root = new LazyTreeNode<>(function, rootState);
        final var iterator = new DepthFirstIterator<>(root);
        while (iterator.hasNext()) {
            final var next = iterator.next().state();
            if (!start.equals(next.coordinate) && isEdge(next.coordinate)) {
                results.add(new Path(start, next.coordinate, next.size()));
            }
        }
        final Multimap<Pair<Coordinate, Coordinate>, Long> all = new Multimap<>();
        return results;
    }

    private boolean isEdge(final Coordinate coordinate) {
        return coordinate.x() == 0 || coordinate.y() == 0 || coordinate.x() == edge || coordinate.y() == edge;
    }

    private static class NextFunction implements NextStateFunction<State> {
        private final Map<Coordinate, Long> seen  = new LinkedHashMap<>();
        private final Paths paths;
        private final Set<Coordinate> coordinates;

        public NextFunction(Paths paths) {
            this.paths = paths;
            coordinates = paths.getCoordinates();
        }

        @Override
        public List<State> apply(final State state) {
            if (seen.containsKey(state.coordinate)) {
                if (seen.get(state.coordinate) <= state.size) {
                    return Collections.emptyList();
                }
            }
            seen.put(state.coordinate, state.size);
            // If we are at the start of a path, find the end
            if (state.start) {
                return paths.getPathsStarting(state.coordinate)
                    .stream()
                    .map(path -> new State(path.to(), false, state.size + path.size()))
                    .toList();
            }
            // If we are at the end of a path, we can hop one step to a new one
            return Direction.getValues(false)
                .stream()
                .map(state.coordinate::move)
                .filter(coordinates::contains)
                .map(c -> new State(c, true, state.size + 1))
                .toList();
        }
    }

    private record State(Coordinate coordinate, boolean start, long size) {
    }

}
