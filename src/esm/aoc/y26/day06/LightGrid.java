package esm.aoc.y26.day06;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import esm.aoc.structures.grid.Coordinate;
import esm.aoc.structures.grid.Direction;
import esm.aoc.structures.grid.Grid;
import esm.aoc.structures.tree.BreadthFirstIterator;
import esm.aoc.structures.tree.LazyTreeNode;

public class LightGrid {

    private final InstructionSet instructionSet;
    private final Grid<String> grid;
    private final Map<String, Coordinate> reverseMap = new LinkedHashMap<>();
    private final int max;

    public LightGrid(final InstructionSet instructionSet, final String root) {
        this.instructionSet = instructionSet;
        final var corner = new Coordinate(0, 0);
        grid = new Grid<>(Map.of(corner, root));
        reverseMap.put(root, corner);
        max = (int) (Math.sqrt(instructionSet.size()) - 1);
    }

    public String getMiddle() {
        return grid.get(new Coordinate(max / 2, max / 2));
    }

    public Coordinate get(final String light) {
        return reverseMap.get(light);
    }

    public void add(final String light) {
        if (reverseMap.containsKey(light)) {
            return; // Needed for root.
        }
        final var position = getPlacement(light);
        grid.put(position, light);
        reverseMap.put(light, position);
    }

    private Coordinate getPlacement(final String light) {
        final List<Coordinate> adjacent = instructionSet.getConnections(light).stream().map(reverseMap::get)
            .filter(Objects::nonNull)
            .toList();
        if (adjacent.isEmpty() || adjacent.size() > 2) {
            throw new IllegalStateException();
        }
        final var first = adjacent.getFirst();
        if (adjacent.size() == 1) {
            final var up = first.move(Direction.UP);
            return (up.y() > max || grid.contains(up)) ? first.move(Direction.RIGHT): up;
        }
        final var second = adjacent.get(1);
        return new Coordinate(Math.max(first.x(), second.x()), Math.max(first.y(), second.y()));
    }

    @Override
    public String toString() {
        return grid.toString();
    }

    public static LightGrid build(final InstructionSet instructionSet) {
        final String rootState = instructionSet.getCorners().iterator().next();
        final ChildFunction function = new ChildFunction(instructionSet);
        final LazyTreeNode<String> root = new LazyTreeNode<>(function, rootState);
        final var iterator = new BreadthFirstIterator<>(root);
        final var lightGrid = new LightGrid(instructionSet, rootState);
        while (iterator.hasNext()) {
            lightGrid.add(iterator.next().state());
        }
        return lightGrid;
    }

    public int getMax() {
        return max;
    }
}
