package esm.aoc.y26.day07;

/**
 * m1 * a = m2 * b + n
 */
public record TwoVariableEquation(
    long m1,
    String a,
    long m2,
    String b,
    long n
) {

    public TwoVariableEquation {
        if (m1 == 0 || m2 == 0) {
            throw new IllegalStateException();
        }
    }

    public static TwoVariableEquation convert(final FromEquation from) {
        // Y = X + distance
        return new TwoVariableEquation(1, from.y(), 1, from.x(), from.distance());
    }

    public void resolve(final Resolver resolver, final ResolvedVariable variable) {
        if (a.equals(variable.name())) {
            // m1 * a = m2 * b + n =>
            // m1 * value = m2 * b + n =>
            // b = ((m1 * value) - n) / m2
            final var bValue = variable.value().multiply(m1).add(-n).divide(m2);
            resolver.resolve(this, new ResolvedVariable(b, bValue));
        }
        if (b.equals(variable.name())) {
            // m1 * a = m2 * b + n =>
            // m1 * a = m2 * value + n =>
            // a = ((m2 * value) + n) / m1
            final var aValue = variable.value().multiply(m2).add(n).divide(m1);
            resolver.resolve(this, new ResolvedVariable(a, aValue));
        }
    }

    public void eliminate(final Resolver resolver, final TwoVariableEquation toEliminate) {
        final long m3 = toEliminate.m1();
        final long m4 = toEliminate.m2();
        final long n2 = toEliminate.n();
        final String a2 = toEliminate.a();
        final String b2 = toEliminate.b();
        // We have m3 * a2 = m4 * b2 + n2
        // Eliminating a2.
        // Replacing it with (m4 * b2 + n2) / m3
        if (a2.equals(a)) {
            // m1 * a = m2 * b + n
            // m1 * (m4 * b2 + n2) / m3 = m2 * b + n
            // m1 * m4 * b2 + m1 * n2 = m2 * m3 * b + m3 * n
            // m1 * m4 * b2 = m2 * m3 * b + m3 * n - m1 * n2
            final var twoVariable = new TwoVariableEquation(m1 * m4, b2, m2 * m3, b, m3 * n - m1 * n2);
            resolver.replace(this, twoVariable);
        }
        if (a2.equals(b)) {
            // m1 * a = m2 * b + n
            // m1 * a = m2 * (m4 * b2 + n2) / m3 + n
            // m1 * m3 * a = m2 * m4 * b2 + m2 * n2 + m3 * n
            final var twoVariable = new TwoVariableEquation(m1 * m3, a, m2 * m4, b2, m2 * n2 + m3 * n);
            resolver.replace(this, twoVariable);
        }
    }
}
