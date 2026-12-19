package esm.aoc.structures.collections;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class MultiSet<T> {

    private final Set<Set<T>> sets = new LinkedHashSet<>();
    private final Map<T, Set<T>> references = new LinkedHashMap<>();

    public void addConnected(final Set<T> ts) {
        if (ts.isEmpty()) {
            return;
        }
        final Set<T> superSet = new HashSet<>(ts);
        for (final var t : ts) {
            if (references.containsKey(t)) {
                final var containing = references.get(t);
                superSet.addAll(containing);
                sets.remove(containing);
            }
        }
        superSet.forEach(t -> references.put(t, superSet));
        sets.add(superSet);
    }

    public Set<Set<T>> getSets() {
        return sets;
    }

    @Override
    public String toString() {
        return sets.stream().map(Objects::toString).collect(Collectors.joining("\n"));
    }

    public Map<T, Set<T>> getReferences() {
        return references;
    }

    public MultiSet<T> copy() {
        final MultiSet<T> copy = new MultiSet<>();
        sets.forEach(copy::addConnected);
        return copy;
    }
}
