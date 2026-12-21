package esm.aoc.y26.day10;

import java.util.List;

import esm.aoc.structures.collections.Utils;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.tree.NextStateFunction;

public class MoveFunction implements NextStateFunction<PathState> {
    private final Region region;

    public MoveFunction(Region region) {
        this.region = region;
    }

    @Override
    public List<PathState> apply(PathState state) {
        return getNextMoves(state.path())
            .stream()
            .map(move -> nextState(state, move))
            .toList();
    }

    private PathState nextState(final PathState state, final Coordinate next) {
        final var path = Utils.addAndCopy(state.path(), next);
        return new PathState(path);
    }

    private List<Coordinate> getNextMoves(final List<Coordinate> path) {
        return region.getMoves(path.getLast()).stream()
            .filter(move -> !path.contains(move))
            .toList();
    }
}

