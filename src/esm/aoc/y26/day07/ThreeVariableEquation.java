package esm.aoc.y26.day07;

/**
 * m1 * a = m2 * b + m3 * c + n
 */
public record ThreeVariableEquation(
    long m1,
    String a,
    long m2,
    String b,
    long m3,
    String c,
    long n
) {

    public static ThreeVariableEquation convert(final BetweenEquation from) {
        // Z is between X and Y
        // 2Z = X + Y
        return new ThreeVariableEquation(2, from.z(), 1, from.x(), 1, from.y(), 0);
    }

    public void resolve(final Resolver resolver, final ResolvedVariable variable) {
        if (a.equals(variable.name())) {
            // m1 * a = m2 * b + m3 * c + n =>
            // m1 * value = m2 * b + m3 * c + n =>
            // m2 * b = -m3 * c - m1 * value - n
            final var twoVariable = new TwoVariableEquation(m2, b, -m3, c, (-m1 * variable.value()) - n);
            resolver.resolve(this, twoVariable);
        }
        if (b.equals(variable.name())) {
            // m1 * a = m2 * b + m3 * c + n =>
            // m1 * a = m2 * value + m3 * c + n =>
            // m1 * a = m3 * c + m2 * value + n
            final var twoVariable = new TwoVariableEquation(m1, a, m3, c, (m2 * variable.value()) + n);
            resolver.resolve(this, twoVariable);
        }
        if (c.equals(variable.name())) {
            // m1 * a = m2 * b + m3 * c + n =>
            // m1 * a = m2 * b + m3 * value + n
            final var twoVariable = new TwoVariableEquation(m1, a, m2, b, (m3 * variable.value()) + n);
            resolver.resolve(this, twoVariable);
        }
    }
}
