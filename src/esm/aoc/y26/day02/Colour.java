package esm.aoc.y26.day02;

public enum Colour {

    RED,
    ORANGE,
    YELLOW,
    GREEN,
    BLUE,
    VIOLET;

    public int getDistance(final Colour waypoint) {
        int size = Colour.values().length;
        if (this == waypoint) {
            return size;
        }
        return (waypoint.ordinal() - this.ordinal() + size) % size;
    }

    public static Colour parse(final String input) {
        return switch (input) {
            case "r" -> RED;
            case "o" -> ORANGE;
            case "y" -> YELLOW;
            case "g" -> GREEN;
            case "b" -> BLUE;
            case "v" -> VIOLET;
            default -> throw new IllegalArgumentException(input);
        };
    }

}
