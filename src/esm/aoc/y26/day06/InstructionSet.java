package esm.aoc.y26.day06;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.structures.collections.Multimap;

public class InstructionSet {
    private final Multimap<String, String> connections = new Multimap<>();

    public void add(final List<String> line) {
        String key = line.getFirst();
        line.subList(1, line.size()).forEach(v -> {
            connections.add(key, v);
            connections.add(v, key);
        });
    }

    @Override
    public String toString() {
        return connections.toString();
    }

    public Set<String> getCorners() {
        return connections.entrySet().stream()
            .filter(e -> e.getValue().size() == 2)
            .map(Map.Entry::getKey)
            .collect(Collectors.toSet());
    }

    public Set<String> getConnections(final String key) {
        return new LinkedHashSet<>(connections.get(key));
    }

    public int size() {
        return connections.size();
    }


}
