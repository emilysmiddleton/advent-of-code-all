package esm.aoc.y26.day08;

import java.util.LinkedHashMap;
import java.util.Map;

import esm.aoc.structures.maths.Quadratic;

public class PasswordGenerator {

    private final String seed;
    private final long start;
    private final int length;
    private final Map<Long, String> chunks = new LinkedHashMap<>();

    public PasswordGenerator(final String seed, final long start, final int length) {
        this.seed = seed;
        this.start = start;
        this.length = length;
        final StringBuilder fullString = new StringBuilder(seed);
        for (int pointer = 0; pointer < 10; pointer++) {
            int windowSize = pointer + 1;
            final var builder = new StringBuilder();
            builder.append(fullString, pointer, pointer + windowSize);
            builder.reverse();
            chunks.put((long) pointer, builder.toString());
            fullString.append(builder);
        }
    }

    public String generate() {
        final StringBuilder builder = new StringBuilder();
        for (long i = 0; i < length; i++) {
            builder.append(getCharAt(i + start - 1));
        }
        return builder.toString();
    }

    private String getChunkNumber(final long index) {
        if (chunks.containsKey(index)) {
            return chunks.get(index);
        }
        System.out.println("Generating chunk: " + index);
        long chunkIndex = getChunkIndex(index);
        long chunkStart = getStartOfChunk(chunkIndex);
        String chunk = getChunkNumber(chunkIndex);
        final StringBuilder builder = new StringBuilder((int) (index + 1));
        builder.append(chunk.substring((int) (index - chunkStart)));
        while (builder.length() <= index) {
            int remaining = Math.toIntExact(index - builder.length()) + 1;
            chunkIndex++;
            chunk = getChunkNumber(chunkIndex);
            builder.append(chunk, 0, Math.min(remaining, chunk.length()));
        }
        builder.reverse();
        chunks.put(index, builder.toString());
        return chunks.get(index);
    }

    private long getStartOfChunk(final long chunkIndex) {
        return seed.length() + (chunkIndex * (chunkIndex + 1) / 2);
    }

    private long getChunkIndex(final long position) {
        return (long) Quadratic.solvePositive(1, 1, (-2 * position) + (2L * seed.length()));
    }

    private char getCharAt(final long position) {
        if (position < seed.length()) {
            return seed.charAt((int) position);
        }
        final long chunkIndex = getChunkIndex(position);
        final long chunkStart = getStartOfChunk(chunkIndex);
        final String chunk = getChunkNumber(chunkIndex);
        return chunk.charAt((int) (position - chunkStart));
    }
}
