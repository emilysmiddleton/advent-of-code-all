package esm.aoc.y26.day07;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import esm.aoc.structures.maths.Fraction;

public class Resolver {

    private final Equations originalEquations;
    private final List<TwoVariableEquation> unresolvedTwo = new ArrayList<>();
    private final List<ThreeVariableEquation> unresolvedThree = new ArrayList<>();
    private final List<ResolvedVariable> resolvedVariablesToProcess = new ArrayList<>();
    private final Map<String, Fraction> resolvedVariables = new LinkedHashMap<>();

    public Resolver(final Equations equations) {
        this.originalEquations = equations;
        equations.fromEquations().stream().map(TwoVariableEquation::convert).forEach(unresolvedTwo::add);
        equations.betweenEquations().stream().map(ThreeVariableEquation::convert).forEach(unresolvedThree::add);
        equations.atEquations().stream()
            .map(at -> new ResolvedVariable(at.x(), new Fraction(at.position())))
            .forEach(resolvedVariablesToProcess::add);
    }

    public void resolveSimple() {
        while (!resolvedVariablesToProcess.isEmpty()) {
            final var next = resolvedVariablesToProcess.removeFirst();
            resolvedVariables.put(next.name(), next.value());
            List.copyOf(unresolvedTwo).forEach(from -> from.resolve(this, next));
            List.copyOf(unresolvedThree).forEach(from -> from.resolve(this, next));
        }
    }

    public void resolveExtended() {
        while (!unresolvedTwo.isEmpty()) {
            final var toEliminate = unresolvedTwo.removeFirst();
            List.copyOf(unresolvedTwo).forEach(from -> from.eliminate(this, toEliminate));
            List.copyOf(unresolvedThree).forEach(from -> from.eliminate(this, toEliminate));
            resolveSimple();
        }
    }

    public Fraction getValue(final String name) {
        return resolvedVariables.get(name);
    }

    public void resolve(final TwoVariableEquation from, final ResolvedVariable variable) {
        unresolvedTwo.remove(from);
        resolvedVariablesToProcess.add(variable);
    }

    public void replace(final ThreeVariableEquation before, final TwoVariableEquation after) {
        unresolvedThree.remove(before);
        unresolvedTwo.add(after);
    }

    public void replace(final ThreeVariableEquation before, final ThreeVariableEquation after) {
        unresolvedThree.remove(before);
        if (after.a().equals(after.b())) {
            // m1 * a = m2 * b + m3 * c + n
            // (m1 - m2) * a = m3 * c + n
            long m1MinusM2 = after.m1() - after.m2();
            if (m1MinusM2 == 0) {
                // c = -n / m3
                final var cValue = new Fraction(-after.n(), after.m3());
                resolvedVariablesToProcess.add(new ResolvedVariable(after.c(), cValue));
            } else {
                unresolvedTwo.add(new TwoVariableEquation(m1MinusM2, after.a(), after.m3(), after.c(), after.n()));
            }
            return;
        }
        if (after.a().equals(after.c())) {
            // m1 * a = m2 * b + m3 * c + n
            // (m1 - m3) * a = m2 * b + n
            long m1MinusM3 = after.m1() - after.m3();
            if (m1MinusM3 == 0) {
                // b = -n / m2
                final var bValue = new Fraction(-after.n(), after.m2());
                resolvedVariablesToProcess.add(new ResolvedVariable(after.b(), bValue));
            } else {
                unresolvedTwo.add(new TwoVariableEquation(m1MinusM3, after.a(), after.m2(), after.b(), after.n()));
            }
            return;
        }
        if (after.b().equals(after.c())) {
            // m1 * a = m2 * b + m3 * c + n
            // m1 * a = (m2 + m3) * b + n
            long m2PlusM3 = after.m2() + after.m3();
            if (m2PlusM3 == 0) {
                // m1 * a = n
                final var aValue = new Fraction(after.n(), after.m1());
                resolvedVariablesToProcess.add(new ResolvedVariable(after.a(), aValue));
            } else {
                unresolvedTwo.add(new TwoVariableEquation(after.m1(), after.a(), m2PlusM3, after.b(), after.n()));
            }
            return;
        }
        unresolvedThree.add(after);
    }

    public void replace(final TwoVariableEquation before, final TwoVariableEquation after) {
        unresolvedTwo.remove(before);
        if (after.a().equals(after.b())) {
            // m1 * a = m2 * b + n
            // (m1 - m2) * a = n
            long m1MinusM2 = after.m1() - after.m2();
            if (m1MinusM2 == 0) {
                throw new IllegalStateException();
            }
            final Fraction aValue = new Fraction(after.n(), m1MinusM2);
            resolvedVariablesToProcess.add(new ResolvedVariable(after.a(), aValue));
            return;
        }
        unresolvedTwo.add(after);
    }
}
