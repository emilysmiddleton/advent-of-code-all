package esm.aoc.y26.day09;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;

public class Square {
    private final List<Listener> listeners = new ArrayList<>();
    private Trace trace;
    private final Coordinate position;
    private final Set<Direction> possibleConnections = new LinkedHashSet<>();
    private final Set<Direction> requiredConnections = new LinkedHashSet<>();

    public Square(final Coordinate position, final Trace trace) {
        this.trace = trace;
        this.position = position;
        if (trace == Trace.DAMAGED) {
            possibleConnections.addAll(Direction.getValues(false));
        } else {
            setConnectionsForKnownTrace();
        }
    }

    public void removeConnection(final Direction direction) {
        possibleConnections.remove(direction);
        checkResolved();
    }

    public Coordinate getPosition() {
        return position;
    }

    public void fireListeners() {
        listeners.forEach(l -> l.accept(this));
    }

    public void registerAdjacent(final Map<Direction, Square> adjacent) {
        for (final var entry : adjacent.entrySet()) {
            entry.getValue().addListener(square -> adjacentChanged(square, entry.getKey()));
        }
    }

    public void addListener(final Listener listener) {
        listeners.add(listener);
    }

    private void adjacentChanged(final Square adjacent, final Direction direction) {
        if (trace != Trace.DAMAGED) {
            return;
        }
        if (!adjacent.getPossibleConnections().contains(direction.opposite())) {
            possibleConnections.remove(direction);
        }
        if (adjacent.getRequiredConnections().contains(direction.opposite())) {
            requiredConnections.add(direction);
            if (requiredConnections.size() == 2) {
                possibleConnections.retainAll(requiredConnections);
            }
        }
        checkResolved();
    }

    public Set<Direction> getPossibleConnections() {
        return possibleConnections;
    }

    public Set<Direction> getRequiredConnections() {
        return requiredConnections;
    }

    public Set<Coordinate> getRequiredConnectionCoordinates() {
        return getRequiredConnections().stream().map(position::move).collect(Collectors.toSet());
    }

    @Override
    public String toString() {
        return trace.toString();
    }

    public Trace getTrace() {
        return trace;
    }

    private void checkResolved() {
        if (trace != Trace.DAMAGED) {
            return;
        }
        if (possibleConnections.size() == 2) {
            trace = Arrays.stream(Trace.values())
                .filter(t -> t.getConnections().equals(possibleConnections))
                .findFirst().orElseThrow();
            setConnectionsForKnownTrace();
            fireListeners();
        }
    }

    private void setConnectionsForKnownTrace() {
        possibleConnections.addAll(trace.getConnections());
        requiredConnections.addAll(trace.getConnections());
    }

    public Set<Trace> getPossibleTraces() {
        return Arrays.stream(Trace.values()).filter(this::isPossible).collect(Collectors.toSet());
    }

    private boolean isPossible(final Trace trace) {
        return trace != Trace.DAMAGED && trace != Trace.OBSTRUCTION &&
            possibleConnections.containsAll(trace.getConnections()) &&
            trace.getConnections().containsAll(requiredConnections);
    }
}
