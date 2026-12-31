package esm.aoc.y26.day07;

import static esm.aoc.input.InputReader.readLines;

public class MainY26D07 {

    static void main(String[] args) {
        final var lines = readLines("2026/day07.txt", s -> s);
        final var equations = EquationParser.parse(lines);
        System.out.println(equations);
        final var resolver = new Resolver(equations);
        resolver.resolveSimple();
        System.out.println(resolver.getValue("SHOVEL_X"));
        System.out.println(resolver.getValue("SHOVEL_Y"));
        resolver.resolveExtended();
        System.out.println(resolver.getValue("X_X"));
        System.out.println(resolver.getValue("X_Y"));
    }

}
