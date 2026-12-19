package esm.aoc.y26.day10;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.tree.NextStateFunction;

public class MoveFunction implements NextStateFunction<State> {

    private final Set<Coordinate> seen = new LinkedHashSet<>();
    private final Region region;

    public MoveFunction(Region region) {
        this.region = region;
    }

    @Override
    public List<State> apply(State state) {
        if (seen.contains(state.robot())) {
            return Collections.emptyList();
        }
        seen.add(state.robot());
        if (region.isShelter(state.robot())) {
            return Collections.emptyList();
        }
        return region.getMoves(state.robot())
            .stream()
            .map(move -> new State(move, state.moves() + 1))
            .toList();
    }
}

