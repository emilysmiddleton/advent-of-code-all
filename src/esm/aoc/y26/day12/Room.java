package esm.aoc.y26.day12;

import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.structures.grid.CharGrid;
import esm.aoc.structures.grid.Coordinate;

public record Room(String name, CharGrid recursive, CharGrid mundane) {

    public Set<Coordinate> getDoors() {
        return mundane.getPerimeter().stream()
            .filter(c -> ".".equals(mundane.get(c)))
            .collect(Collectors.toSet());
    }

}
