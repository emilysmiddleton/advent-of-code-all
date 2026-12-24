package esm.aoc.y26.day11;

import java.util.Collections;
import java.util.List;

import esm.aoc.utils.Utils;

import static esm.aoc.utils.Utils.saturatedAdd;
import static esm.aoc.utils.Utils.saturatedSubtract;

public record ItemRange(long from, long to, long count) {


    public boolean contains(final long value) {
        return from >= value && to <= value ||
               to >= value && from <= value;
    }

    public ItemRange add(final long value) {
        return new ItemRange(saturatedAdd(from, value), saturatedAdd(to, value), count);
    }

    public ItemRange subtract(final long value) {
        return new ItemRange(saturatedSubtract(value, from), saturatedSubtract(value, to), count);
    }

    public List<ItemRange> addIfLessThan(final long value, final long test) {
        if (from < test && to < test) {
            return Collections.singletonList(add(value));
        }
        if (from >= test && to >= test) {
            return Collections.singletonList(this);
        }
        if (from <= to) {
            final var range1 = new ItemRange(from, test - 1, count);
            final var range2 = new ItemRange(test, to, count);
            return List.of(range1.add(value), range2);
        }
        final var range1 = new ItemRange(from, test, count);
        final var range2 = new ItemRange(test - 1, to, count);
        return List.of(range1, range2.add(value));
    }

    public List<ItemRange> addIfMoreThan(final long value, final long test) {
        if (from > test && to > test) {
            return Collections.singletonList(add(value));
        }
        if (from <= test && to <= test) {
            return Collections.singletonList(this);
        }
        if (from <= to) {
            final var range1 = new ItemRange(from, test, count);
            final var range2 = new ItemRange(test + 1, to, count);
            return List.of(range1, range2.add(value));
        }
        final var range1 = new ItemRange(from, test + 1, count);
        final var range2 = new ItemRange(test, to, count);
        return List.of(range1.add(value), range2);
    }

    public List<ItemRange> subtractIfLessThan(final long value, final long test) {
        if (from < test && to < test) {
            return Collections.singletonList(subtract(value));
        }
        if (from >= test && to >= test) {
            return Collections.singletonList(this);
        }
        if (from <= to) {
            final var range1 = new ItemRange(from, test - 1, count);
            final var range2 = new ItemRange(test, to, count);
            return List.of(range1.subtract(value), range2);
        }
        final var range1 = new ItemRange(from, test, count);
        final var range2 = new ItemRange(test - 1, to, count);
        return List.of(range1, range2.subtract(value));
    }

    public List<ItemRange> subtractIfMoreThan(final long value, final long test) {
        if (from > test && to > test) {
            return Collections.singletonList(subtract(value));
        }
        if (from <= test && to <= test) {
            return Collections.singletonList(this);
        }
        if (from <= to) {
            final var range1 = new ItemRange(from, test, count);
            final var range2 = new ItemRange(test + 1, to, count);
            return List.of(range1, range2.subtract(value));
        }
        final var range1 = new ItemRange(from, test + 1, count);
        final var range2 = new ItemRange(test, to, count);
        return List.of(range1.subtract(value), range2);
    }

}
