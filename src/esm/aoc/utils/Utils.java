package esm.aoc.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

public class Utils {

    public static boolean even(final int value) {
        return value % 2 == 0;
    }

    public static int sum(final Collection<Integer> values) {
        return values.stream().reduce(Integer::sum).orElse(0);
    }

    public static long sumLong(final Collection<Long> values) {
        return values.stream().reduce(Long::sum).orElse(0L);
    }

    public static long product(final Collection<Integer> values) {
        return values.stream().reduce((a, b) -> a * b).orElse(0);
    }

    public static long productLong(final Collection<Long> values) {
        return values.stream().reduce((a, b) -> a * b).orElse(0L);
    }

    public static <T> void reverseConsume(final List<T> things, final Consumer<T> consumer) {
        final List<T> reversed = new ArrayList<>(things);
        Collections.reverse(reversed);
        reversed.forEach(consumer);
    }

    public static <T> T getMiddle(final List<T> input) {
        return input.get(input.size() / 2);
    }

    public static long saturatedAdd(long a, long b) {
        if (b > 0 && a > Long.MAX_VALUE - b) {
            return Long.MAX_VALUE;
        }
        if (b < 0 && a < Long.MIN_VALUE - b) {
            return Long.MIN_VALUE;
        }
        return a + b;
    }

    public static long saturatedSubtract(long a, long b) {
        if (b > 0 && a < Long.MIN_VALUE + b) {
            return Long.MIN_VALUE;
        }
        if (b < 0 && a > Long.MAX_VALUE + b) {
            return Long.MAX_VALUE;
        }
        return a - b;
    }

    public static long divideExactly(final long top, final long bottom) {
        if (top % bottom != 0) {
            throw new IllegalStateException();
        }
        return top / bottom;
    }

}
