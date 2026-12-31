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
        if (a.equals(variable.name())) {
            // m1 * a = m2 * b + m3 * c + n =>
            // m1 * value = m2 * b + m3 * c + n =>
            // m2 * b = -m3 * c - m1 * value - n
            final var newN = variable.value().multiply(-m1).add(-n);
            final var twoVariable = new TwoVariableEquation(m2 * newN.bottom(), b, -m3 * newN.bottom(), c, newN.top());
            resolver.replace(this, twoVariable);
        }
        if (b.equals(variable.name())) {
            // m1 * a = m2 * b + m3 * c + n =>
            // m1 * a = m2 * value + m3 * c + n =>
            // m1 * a = m3 * c + m2 * value + n
            final var newN = variable.value().multiply(m2).add(n);
            final var twoVariable = new TwoVariableEquation(m1 * newN.bottom(), a, m3 * newN.bottom(), c, newN.top());
            resolver.replace(this, twoVariable);
        }
        if (c.equals(variable.name())) {
            // m1 * a = m2 * b + m3 * c + n =>
            // m1 * a = m2 * b + m3 * value + n
            final var newN = variable.value().multiply(m3).add(n);
            final var twoVariable = new TwoVariableEquation(m1 * newN.bottom(), a, m2 * newN.bottom(), b, newN.top());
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
