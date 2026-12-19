package esm.aoc.y26.day09;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import esm.aoc.structures.collections.MultiSet;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Grid;
import esm.aoc.structures.tree.NextStateFunction;

public class NextTracesFunction implements NextStateFunction<State> {

    private final List<Set<Coordinate>> pools = new ArrayList<>();

    public NextTracesFunction(final MultiSet<Coordinate> damaged) {
        this.pools.addAll(damaged.getSets());
        final var place = damaged.getReferences().get(new Coordinate(4, 0));
        System.out.println(place);
    }

    @Override
    public List<State> apply(State state) {
        if (state.isLeaf()) {
            return Collections.emptyList();
        }
        final int nextIndex = state.poolIndex() + 1;
        final Set<Coordinate> pool = pools.get(nextIndex);
        if (pool.contains(new Coordinate(4, 4))) {
            System.out.println();
        }
        return TraceEnumerator.findOptions(state.grid(), pool)
            .stream()
            .map(option -> nextState(state, nextIndex, option))
            .filter(s -> s.isLeaf() || !containsLoop(s))
            .toList();
    }

    private State nextState(final State previous, int nextIndex, final Map<Coordinate, Trace> option) {
        final Map<Coordinate, Square> combined = new LinkedHashMap<>(previous.grid().getMap());
        option.forEach((key, value) -> combined.put(key, new Square(key, value)));
        final boolean isLeaf = nextIndex == pools.size() - 1;
        final MultiSet<Coordinate> combinedPools = previous.pools().copy();
        option.forEach((key, value) -> combinedPools.addConnected(getConnected(key, value)));
        return new State(new Grid<>(combined), combinedPools, nextIndex, isLeaf);
    }

    private boolean containsLoop(final State state) {
        for (final var set : state.pools().getSets()) {
            // It's a loop if every coordinate within the set only connects to other coordinates within the set.
            final boolean loop = set.stream().allMatch(c -> {
                final Set<Coordinate> connections = state.grid().get(c).getRequiredConnectionCoordinates();
                return set.containsAll(connections);
            });
            if (loop) {
                System.out.println("Discarding looped option");
                return true;
            }
        }
        return false;
    }

    private Set<Coordinate> getConnected(final Coordinate coordinate, final Trace trace) {
        final Set<Coordinate> connected = new LinkedHashSet<>();
        connected.add(coordinate);
        trace.getConnections().stream().map(coordinate::move).forEach(connected::add);
        return connected;
    }

}
