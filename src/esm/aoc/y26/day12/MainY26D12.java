package esm.aoc.y26.day12;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import esm.aoc.input.InputMapper;
import esm.aoc.structures.grid.CharGrid;

import static esm.aoc.input.InputReader.readGroups;

public class MainY26D12 {

    static void main(String[] args) {
        final var rooms = parseInput();
        rooms.expand(9);
        final var result = rooms.getPaths("T", 9).getPaths().iterator().next().size();
        System.out.println(result);
    }

    private static Rooms parseInput() {
        final List<CharGrid> grids = readGroups("2026/day12.txt", InputMapper::readCharGrid);
        final Map<String, Room> rooms = new LinkedHashMap<>();
        for (int i = 0; i < grids.size(); i += 4) {
            final String name = grids.get(i).get(6, 0);
            rooms.put(name, new Room(name, grids.get(i + 1), grids.get(i + 2)));
        }
        return new Rooms(rooms);
    }

}
