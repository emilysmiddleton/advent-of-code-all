package esm.aoc.y26.day05;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.input.InputReader;
import esm.aoc.utils.Utils;

public class MainY26D05 {

    static void main(String[] args) {
        final List<Instruction> instructions = InputReader.readSeparated("2026/day05.txt", " ").getFirst()
            .stream().map(Instruction::parse).toList();
        System.out.println(solvePart1(instructions));
        System.out.println(solvePart2(instructions));
    }

    private static int solvePart1(final List<Instruction> instructions) {
        final Set<Integer> numbers = new LinkedHashSet<>();
        numbers.add(0);
        for (int i = 0; i < 3; i++) {
            numbers.addAll(getPossibleNextNumber(numbers, instructions));
        }
        return Utils.sum(numbers);
    }

    private static int solvePart2(final List<Instruction> instructions) {
        final List<Instruction> limitedInstructions = instructions.stream().map(MainY26D05::limitOutput).toList();
        final Set<Integer> allNumbers = new LinkedHashSet<>();
        Set<Integer> newNumbers = new LinkedHashSet<>();
        allNumbers.add(0);
        newNumbers.add(0);
        while (!newNumbers.isEmpty()) {
            final var nextNumbers = getPossibleNextNumber(newNumbers, limitedInstructions);
            newNumbers = new LinkedHashSet<>(nextNumbers);
            newNumbers.removeAll(allNumbers);
            allNumbers.addAll(nextNumbers);
        }
        return Utils.sum(allNumbers);
    }

    private static Set<Integer> getPossibleNextNumber(final Set<Integer> start, final List<Instruction> instructions) {
        return start.stream()
            .map(i -> getPossibleNextNumber(i, instructions))
            .flatMap(Collection::stream)
            .collect(Collectors.toSet());
    }

    private static Set<Integer> getPossibleNextNumber(final int start, final List<Instruction> instructions) {
        return instructions.stream().map(in -> in.apply(start)).collect(Collectors.toSet());
    }

    private static Instruction limitOutput(final Instruction instruction) {
        return i -> {
            final var output = instruction.apply(i);
            return (output > 9999) ? i : output;
        };
    }

}
