package esm.aoc.y26.day11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import esm.aoc.structures.collections.Multimap;
import esm.aoc.structures.collections.Pair;
import esm.aoc.utils.Utils;

public class Applier {

    private final List<Instruction> instructions;

    public Applier(List<Instruction> instructions) {
        this.instructions = instructions;
    }

    public List<ItemRange> solve(final ItemRange start) {
        List<ItemRange> result = Collections.singletonList(start);
        for (final var instruction : instructions) {
            result = apply(instruction, result);
            System.out.println(result.size());
        }
        return result;
    }

    private List<ItemRange> apply(final Instruction instruction, final List<ItemRange> list) {
        final Multimap<Pair<Long, Long>, Long> multimap = new Multimap<>();
        for (final var previous : list) {
            final var next = apply(instruction, previous);
            next.forEach(r -> multimap.add(new Pair<>(r.from(), r.to()), previous.count()));
        }
        final List<ItemRange> result = new ArrayList<>();
        for (final var entry : multimap.entrySet()) {
            long newCount = Utils.sumLong(entry.getValue());
            result.add(new ItemRange(entry.getKey().left(), entry.getKey().right(), newCount));
        }
        return result;
    }

    private List<ItemRange> apply(final Instruction instruction, final ItemRange range) {
        return switch (instruction.type()) {
            case ADD -> Collections.singletonList(range.add(instruction.value()));
            case ADD_LT -> range.addIfLessThan(instruction.value(), instruction.test().get());
            case ADD_MT -> range.addIfMoreThan(instruction.value(), instruction.test().get());
            case SUBTRACT -> Collections.singletonList(range.subtract(instruction.value()));
            case SUBTRACT_LT -> range.subtractIfLessThan(instruction.value(), instruction.test().get());
            case SUBTRACT_MT -> range.subtractIfMoreThan(instruction.value(), instruction.test().get());
        };
    }
}
