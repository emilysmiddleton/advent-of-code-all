package esm.aoc.y26.day07;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Resolver {

    private final Equations originalEquations;
    private final List<TwoVariableEquation> unresolvedFrom = new ArrayList<>();
    private final List<ThreeVariableEquation> unresolvedBetween = new ArrayList<>();
    private final List<ResolvedVariable> resolvedVariablesToProcess = new ArrayList<>();
    private final Map<String, Long> resolvedVariables = new LinkedHashMap<>();

    public Resolver(final Equations equations) {
        this.originalEquations = equations;
        equations.fromEquations().stream().map(TwoVariableEquation::convert).forEach(unresolvedFrom::add);
        equations.betweenEquations().stream().map(ThreeVariableEquation::convert).forEach(unresolvedBetween::add);
        equations.atEquations().stream()
            .map(at -> new ResolvedVariable(at.x(), at.position()))
            .forEach(resolvedVariablesToProcess::add);
    }

    public void resolve() {
        while (!resolvedVariablesToProcess.isEmpty()) {
            final var next = resolvedVariablesToProcess.removeFirst();
            System.out.println(next);
            resolvedVariables.put(next.name(), next.value());
            List.copyOf(unresolvedFrom).forEach(from -> from.resolve(this, next));
            List.copyOf(unresolvedBetween).forEach(from -> from.resolve(this, next));
        }
    }

    public Long getValue(final String name) {
        return resolvedVariables.get(name);
    }

    public void resolve(final TwoVariableEquation from, final ResolvedVariable variable) {
        unresolvedFrom.remove(from);
        resolvedVariablesToProcess.add(variable);
    }

    public void resolve(final ThreeVariableEquation between, final TwoVariableEquation from) {
        unresolvedBetween.remove(between);
        unresolvedFrom.add(from);
    }
}
