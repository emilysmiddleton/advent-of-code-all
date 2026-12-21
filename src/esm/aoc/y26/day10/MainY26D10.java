package esm.aoc.y26.day10;

import java.util.List;

import esm.aoc.input.InputMapper;

import static esm.aoc.input.InputReader.readGroups;

public class MainY26D10 {

    static void main(String[] args) {
        final List<Region> regions = readGroups("2026/day10.txt", InputMapper::readCharGrid).stream().map(Region::new).toList();
        long part1 = 1;
        long part2 = 1;
        for (final var region : regions) {
            System.out.println(region);
            final var solver = new Solver(region);
            final long subtotal1 = solver.solveSingle();
            final long subtotal2 = solver.solveMultiple();
            part1 = part1 * subtotal1;
            part2 = part2 * subtotal2;
        }
        System.out.println(part1);
        System.out.println(part2);
    }

}
