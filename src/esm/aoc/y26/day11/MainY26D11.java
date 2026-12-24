package esm.aoc.y26.day11;

import java.util.List;

import static esm.aoc.input.InputReader.readLines;

public class MainY26D11 {

    static void main(String[] args) {
        final List<Instruction> instructions = readLines("2026/day11.txt", InstructionParser::parse);
        final var applier = new Applier(instructions);
        final var part1 = applier.solve(new ItemRange(2026, 2026, 1)).getFirst().from();
        System.out.println(part1);
        final var ranges = applier.solve(new ItemRange(Long.MIN_VALUE, Long.MAX_VALUE, 1));
        final var total = ranges.stream().filter(range -> range.contains(2026)).mapToLong(ItemRange::count).sum();
        System.out.println(total);
    }

}
