package esm.aoc.y26.day07;

import java.util.ArrayList;
import java.util.List;

import esm.aoc.structures.maths.Fraction;

public record ConvertedEquations(
    List<ResolvedVariable> variables,
    List<TwoVariableEquation> two,
    List<ThreeVariableEquation> three
){

    public static ConvertedEquations convert(final Equations equations) {
        final List<ResolvedVariable> variables = new ArrayList<>();
        final List<TwoVariableEquation> two = new ArrayList<>();
        final List<ThreeVariableEquation> three = new ArrayList<>();
        equations.fromEquations().stream().map(TwoVariableEquation::convert).forEach(two::add);
        equations.betweenEquations().stream().map(ThreeVariableEquation::convert).forEach(three::add);
        equations.atEquations().stream()
            .map(at -> new ResolvedVariable(at.x(), new Fraction(at.position())))
            .forEach(variables::add);
        return new ConvertedEquations(variables, two, three);
    }
}
