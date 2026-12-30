package esm.aoc.y26.day12;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Rooms {
    private final Map<String, Room> rooms;
    private final List<Map<String, Paths>> expanded = new ArrayList<>();
    private final int width;

    public Rooms(Map<String, Room> rooms) {
        this.rooms = rooms;
        width = (int) rooms.values().iterator().next().mundane().getWidth();
    }

    public Paths getPaths(final String room, final int depth) {
        return expanded.get(depth).get(room);
    }

    public void expand(final int iterations) {
        addMundanePaths();
        for (int i = 1; i <= iterations; i++) {
            System.out.println("Iteration " + i);
            final var finder = new RecursivePathFinder(this, i);
            final var result = finder.expand();
            expanded.add(result);
        }
    }

    public Map<String, Room> getRooms() {
        return rooms;
    }

    public int getWidth() {
        return width;
    }

    private void addMundanePaths() {
        final var finder = new MundanePathFinder();
        final Map<String, Paths> map = new LinkedHashMap<>();
        for (final var room : rooms.values()) {
            final var paths = finder.findPaths(room);
            map.put(room.name(), new Paths(paths));
        }
        expanded.add(map);
    }

    public Map<String, Paths> getExpandedAtDepth(int depth) {
        return expanded.get(depth);
    }
}
