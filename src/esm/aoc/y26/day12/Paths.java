package esm.aoc.y26.day12;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import esm.aoc.structures.grid.Coordinate;

public class Paths {

    private final Set<Path> paths = new LinkedHashSet<>();

    public Paths() {
    }

    public Paths(final Set<Path> paths) {
        addAll(paths);
    }

    public void add(final Path path) {
        paths.add(path);
    }

    public void addAll(final Paths paths) {
        addAll(paths.getPaths());
    }

    public void addAll(final Set<Path> paths) {
        this.paths.addAll(paths);
    }

    public Set<Coordinate> getCoordinates() {
        return paths.stream().flatMap(p -> Stream.of(p.from(), p.to())).collect(Collectors.toSet());
    }

    public Set<Path> getPaths() {
        return paths;
    }

    public Set<Path> getPathsStarting(final Coordinate start) {
        return paths.stream().filter(p -> p.from().equals(start)).collect(Collectors.toSet());
    }

    @Override
    public String toString() {
        return paths.toString();
    }
}
