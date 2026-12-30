package esm.aoc.y26.day07;

import esm.aoc.utils.Utils;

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

    public static TwoVariableEquation convert(final FromEquation from) {
        // Y = X + distance
        return new TwoVariableEquation(1, from.y(), 1, from.x(), from.distance());
    }

    public void resolve(final Resolver resolver, final ResolvedVariable variable) {
        if (a.equals(variable.name())) {
            // m1 * a = m2 * b + n =>
            // m1 * value = m2 * b + n =>
            // b = ((m1 * value) - n) / m2
            final var bValue = Utils.divideExactly((m1 * variable.value()) - n, m2);
            resolver.resolve(this, new ResolvedVariable(b, bValue));
        }
        if (b.equals(variable.name())) {
            // m1 * a = m2 * b + n =>
            // m1 * a = m2 * value + n =>
            // a = ((m2 * value) + n) / m1
            final var aValue = Utils.divideExactly((m2 * variable.value()) + n, m1);
            resolver.resolve(this, new ResolvedVariable(a, aValue));
        }
    }

}
