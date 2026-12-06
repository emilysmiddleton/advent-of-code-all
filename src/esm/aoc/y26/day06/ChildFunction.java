package esm.aoc.y26.day06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class ChildFunction implements Function<String, List<String>> {

    private final Set<String> seen = new LinkedHashSet<>();
    private final InstructionSet mappings;

    public ChildFunction(final InstructionSet mappings) {
        this.mappings = mappings;
    }

    @Override
    public List<String> apply(final String state) {
        final Set<String> next = new LinkedHashSet<>(mappings.getConnections(state));
        next.removeAll(seen);
        seen.addAll(next);
        return new ArrayList<>(next);
    }
}
