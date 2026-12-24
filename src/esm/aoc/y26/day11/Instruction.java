package esm.aoc.y26.day11;

import java.util.Optional;

public record Instruction(Type type, long value, Optional<Long> test) {

    enum Type {
        ADD,
        ADD_LT,
        ADD_MT,
        SUBTRACT,
        SUBTRACT_LT,
        SUBTRACT_MT
    }

}
