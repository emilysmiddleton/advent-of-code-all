package esm.aoc.y26.day07;

import java.util.ArrayList;
import java.util.List;

public class EquationParser {


    public static Equations parse(final List<String> lines) {
        final List<AtEquation> atEquations = new ArrayList<>();
        final List<FromEquation> fromEquations = new ArrayList<>();
        final List<BetweenEquation> betweenEquations = new ArrayList<>();
        for (final var line : lines) {
            if (line.contains(" at ")) {
                atEquations.addAll(parseAt(line));
            }
            if (line.contains(" from ")) {
                fromEquations.addAll(parseFrom(line));
            }
            if (line.contains(" between ")) {
                betweenEquations.addAll(parseBetween(line));
            }
        }
        return new Equations(atEquations, fromEquations, betweenEquations);
    }

    /**
     * X is at 10606,13707
     */
    private static List<AtEquation> parseAt(final String line) {
        final var split = line.split(" is at |,");
        return List.of(
            new AtEquation(x(split[0]), Long.parseLong(split[1])),
            new AtEquation(y(split[0]), Long.parseLong(split[2]))
        );
    }

    /**
     * Y is -2,+8 from X
     */
    private static List<FromEquation> parseFrom(final String line) {
        final var split = line.split(" is | from |,");
        return List.of(
            new FromEquation(x(split[0]), x(split[3]), Long.parseLong(split[1])),
            new FromEquation(y(split[0]), y(split[3]), Long.parseLong(split[2]))
        );
    }

    /**
     * Z is between X and Y
     */
    private static List<BetweenEquation> parseBetween(final String line) {
        final var split = line.split(" is between | and ");
        return List.of(
            new BetweenEquation(x(split[0]), x(split[1]), x(split[2])),
            new BetweenEquation(y(split[0]), y(split[1]), x(split[2]))
        );
    }

    private static String x(final String name) {
        return name + "_X";
    }

    private static String y(final String name) {
        return name + "_Y";
    }
}
