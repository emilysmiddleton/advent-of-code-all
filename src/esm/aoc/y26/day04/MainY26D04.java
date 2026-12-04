package esm.aoc.y26.day04;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import esm.aoc.input.InputReader;
import esm.aoc.utils.Utils;

public class MainY26D04 {

    static void main(String[] args) {
        final List<List<String>> lines = InputReader.readSeparated("2026/day04.txt", "");
        System.out.println(part1(lines));
        System.out.println(part2(lines));
    }

    private static int part1(final List<List<String>> lines) {
        return Utils.sum(lines.stream().map(MainY26D04::findSmallestRepeat).toList());
    }

    private static int part2(final List<List<String>> lines) {
        final List<String> barcode = lines.stream()
            .flatMap(Collection::stream)
            .toList();
        return findSmallestRepeat(barcode);
    }

    private static int findSmallestRepeat(final List<String> barcode) {
        for (int i = 1; i < barcode.toArray().length; i++) {
            if (canRepeat(barcode, i)) {
                return i;
            }
        }
        return barcode.size();
    }

    private static boolean canRepeat(final List<String> barcode, final int width) {
        for(int i = 0; i < width; i++) {
            final Set<String> colours = new LinkedHashSet<>();
            for (int j = 0; i + j < barcode.size(); j += width) {
                final var colour = barcode.get(j + i);
                if (!"?".equals(colour)) {
                    colours.add(colour);
                }
                if (colours.size() > 1) {
                    return false;
                }
            }
        }
        return true;
    }
}
