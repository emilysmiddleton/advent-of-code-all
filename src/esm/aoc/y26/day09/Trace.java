package esm.aoc.y26.day09;

import java.util.Arrays;
import java.util.EnumSet;

import esm.aoc.structures.grid.Direction;

public enum Trace {

    TOP_RIGHT("7", EnumSet.of(Direction.LEFT, Direction.DOWN)),
    TOP_LEFT("F", EnumSet.of(Direction.RIGHT, Direction.DOWN)),
    BOTTOM_RIGHT("J", EnumSet.of(Direction.LEFT, Direction.UP)),
    BOTTOM_LEFT("L", EnumSet.of(Direction.RIGHT, Direction.UP)),
    DAMAGED(".", EnumSet.noneOf(Direction.class)),
    OBSTRUCTION("#", EnumSet.noneOf(Direction.class)),
    VERTICAL("|", EnumSet.of(Direction.UP, Direction.DOWN)),
    HORIZONAL("-", EnumSet.of(Direction.LEFT, Direction.RIGHT));

    private final String representation;
    private final EnumSet<Direction> connections;

    Trace(final String representation, final EnumSet<Direction> connections) {
        this.representation = representation;
        this.connections = connections;
    }

    public String getRepresentation() {
        return representation;
    }

    public EnumSet<Direction> getConnections() {
        return connections;
    }

    public static Trace parse(final String input) {
        return Arrays.stream(Trace.values())
            .filter(t -> input.equals(t.getRepresentation()))
            .findFirst().orElseThrow();
    }

    @Override
    public String toString() {
        return representation;
    }


}
