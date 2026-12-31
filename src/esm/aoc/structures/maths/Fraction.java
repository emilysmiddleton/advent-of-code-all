package esm.aoc.structures.maths;

public record Fraction(long top, long bottom) {
    public Fraction(long top) {
        this(top, 1);
    }

    public Fraction(long top, long bottom) {
        if (bottom == 0) {
            throw new IllegalArgumentException();
        }
        if (top % bottom == 0) {
            this.top = top / bottom;
            this.bottom = 1;
        } else {
            this.top = top;
            this.bottom = bottom;
        }
    }

    public Fraction multiply(final long factor) {
        return new Fraction(top * factor, bottom);
    }

    public Fraction add(final long value) {
        return new Fraction(top + (value * bottom), bottom);
    }

    public Fraction divide(final long value) {
        return new Fraction(top, bottom * value);
    }

    @Override
    public String toString() {
        return top + "/" + bottom;
    }
}
