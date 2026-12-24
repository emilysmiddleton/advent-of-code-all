package esm.aoc.y26.day11;

import java.util.Optional;

public class InstructionParser {

    private static final String ADD_PREFIX = "acc = acc + ";
    public static Instruction parse(final String instruction) {
        final String[] split = instruction.split(" if ");
        return new Instruction(getType(split), getValue(split), getTest(split));
    }

    private static long getValue(final String[] parts) {
        return parts[0].startsWith(ADD_PREFIX) ?
            Long.parseLong(parts[0].substring(12)) :
            Long.parseLong(parts[0].substring(6, parts[0].length() - 6));
    }

    private static Optional<Long> getTest(final String[] parts) {
        if (parts.length == 1) {
            return Optional.empty();
        }
        return Optional.of(Long.parseLong(parts[1].substring(6)));
    }

    private static Instruction.Type getType(String[] parts) {
        boolean add = parts[0].startsWith(ADD_PREFIX);
        if (add) {
            if (parts.length == 1) {
                return Instruction.Type.ADD;
            }
            return parts[1].contains(">") ? Instruction.Type.ADD_MT : Instruction.Type.ADD_LT;
        }
        if (parts.length == 1) {
            return Instruction.Type.SUBTRACT;
        }
        return parts[1].contains(">") ? Instruction.Type.SUBTRACT_MT : Instruction.Type.SUBTRACT_LT;
    }

}
