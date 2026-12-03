package esm.aoc.y26.day03;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;

public class Square {

    private final int size;
    private final Coordinate bottomLeft;
    private final Coordinate bottomRight;
    private final Coordinate topLeft;
    private final Coordinate topRight;

    public Square(final int size) {
        this(
            size,
            new Coordinate(0, 0),
            new Coordinate(size, 0),
            new Coordinate(0, size),
            new Coordinate(size, size)
        );
    }

    public Square(final int size, final Coordinate bottomLeft, final Coordinate bottomRight, final Coordinate topLeft, final Coordinate topRight) {
        this.size = size;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.topLeft = topLeft;
        this.topRight = topRight;
    }

    public Square rotate() {
        return new Square(
            size,
            bottomLeft.move(Direction.UP),
            bottomRight.move(Direction.LEFT),
            topLeft.move(Direction.RIGHT),
            topRight.move(Direction.DOWN)
        );
    }

    public Square move(final Coordinate newBottomLeft) {
        return new Square(
            size,
            bottomLeft.add(newBottomLeft),
            bottomRight.add(newBottomLeft),
            topLeft.add(newBottomLeft),
            topRight.add(newBottomLeft)
        );
    }

    final Set<Coordinate> getCorners() {
        return Set.of(bottomLeft, bottomRight, topLeft, topRight);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Square square = (Square) o;
        return size == square.size && Objects.equals(bottomLeft, square.bottomLeft) && Objects.equals(bottomRight, square.bottomRight) && Objects.equals(topLeft, square.topLeft) && Objects.equals(topRight, square.topRight);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, bottomLeft, bottomRight, topLeft, topRight);
    }

    @Override
    public String toString() {
        return new CharGrid(Map.of(
            bottomLeft, "#", bottomRight, "#", topLeft, "#", topRight, "#"
        )).toString();
    }

    public int getSize() {
        return size;
    }
}
