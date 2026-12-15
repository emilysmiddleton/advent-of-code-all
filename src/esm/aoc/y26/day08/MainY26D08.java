package esm.aoc.y26.day08;

import java.util.List;

import static esm.aoc.input.InputReader.readSeparated;

public class MainY26D08 {

    private static final long ADD = 100_000_000_000_000L;

    static void main(String[] args) {
        final List<String> lines = readSeparated("2026/day08.txt", ": ").stream().map(List::getLast).toList();
        String seed = lines.get(0);
        int start = Integer.parseInt(lines.get(1));
        int length = Integer.parseInt(lines.get(2));
        System.out.println(generate(seed, start, length));
        System.out.println(generate(seed, start + ADD, length));
    }

    private static String generate(final String seed, final long start, final int length) {
        PasswordGenerator generator = new PasswordGenerator(seed, start, length);
        return generator.generate();

    }


}
