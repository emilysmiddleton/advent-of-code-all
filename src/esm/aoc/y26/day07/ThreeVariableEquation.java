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

    public ThreeVariableEquation {
        if (m1 == 0 || m2 == 0 || m3 == 0) {
            throw new IllegalStateException();
        }
    }

    public static ThreeVariableEquation convert(final BetweenEquation from) {
        // Z is between X and Y
        // 2Z = X + Y
        return new ThreeVariableEquation(2, from.z(), 1, from.x(), 1, from.y(), 0);
    }

    public void resolve(final Resolver resolver, final ResolvedVariable variable) {
        boolean aMatches = a.equals(variable.name());
        boolean bMatches = b.equals(variable.name());
        boolean cMatches = c.equals(variable.name());
        if (!(aMatches || bMatches || cMatches)) {
            return;
        }
        final long value = variable.value().top();
        final long factor = variable.value().bottom();
        final long m1f = m1 * factor;
        final long m2f = m2 * factor;
        final long m3f = m3 * factor;
        final long nf = n * factor;
        if (aMatches) {
            // m1f * a = m2f * b + m3f * c + nf =>
            // m1f * value/f = m2f * b + m3f * c + nf =>
            // m2f * b = -m3f * c + m1 * value - nf
            final var twoVariable = new TwoVariableEquation(m2f, b, -m3f, c, m1 * value - nf);
            resolver.replace(this, twoVariable);
        }
        if (bMatches) {
            // m1f * a = m2f * b + m3f * c + nf
            // m1f * a = m2f * value/f + m3f * c + nf
            // m1f * a = m3f * c + nf + m2 * value
            final var twoVariable = new TwoVariableEquation(m1f, a, m3f, c, m2 * value + nf);
            resolver.replace(this, twoVariable);
        }
        if (cMatches) {
            // m1f * a = m2f * b + m3f * c + nf
            // m1f * a = m2f * value/f + m3f * c + nf
            // m1f * a = m2f * b + m3f * value / f + nf
            final var twoVariable = new TwoVariableEquation(m1f, a, m2f, b, m3 * value + nf);
            resolver.replace(this, twoVariable);
        }
    }

    public void eliminate(final Resolver resolver, final TwoVariableEquation toEliminate) {
        final long m4 = toEliminate.m1();
        final long m5 = toEliminate.m2();
        final long n2 = toEliminate.n();
        final String a2 = toEliminate.a();
        final String b2 = toEliminate.b();
        // We have m4 * a2 = m5 * b2 + n2
        // Eliminating a2.
        // Replacing it with (m5 * b2 + n2) / m4
        if (a2.equals(a)) {
            // m1 * a = m2 * b + m3 * c + n
            // m1 * (m5 * b2 + n2) / m4 = m2 * b + m3 * c + n
            // m1 * m5 * b2 + m1 * n2 = m2 * m4 * b + m3 * m4 * c + m4 * n
            // m1 * m5 * b2 = m2 * m4 * b + m3 * m4 * c + m4 * n - m1 * n2
            final var newThree = new ThreeVariableEquation(m1 * m5, b2, m2 * m4, b, m3 * m4, c, m4 * n - m1 * n2);
            resolver.replace(this, newThree);
            return;
        }
        if (a2.equals(b)) {
            // m1 * a = m2 * b + m3 * c + n
            // m1 * a = m2 * (m5 * b2 + n2) / m4 + m3 * c + n
            // m1 * m4 * a = m2 * m5 * b2 + m3 * m4 * c + m2 * n2 + m4 * n
            final var newThree = new ThreeVariableEquation(m1 * m4, a, m2 * m5, b2, m3 * m4, c, m2 * n2 + m4 * n);
            resolver.replace(this, newThree);
        }
        if (a2.equals(c)) {
            // m1 * a = m2 * b + m3 * c + n
            // m1 * a = m2 * b + m3 * (m5 * b2 + n2) / m4 + n
            // m1 * m4 * a = m2 * m4 * b + m3 * m5 * b2 + m3 * n2 + m4 * n
            final var newThree = new ThreeVariableEquation(m1 * m4, a, m2 * m4, b, m3 * m5, b2, m3 * n2 + m4 * n);
            resolver.replace(this, newThree);
        }
    }
}
