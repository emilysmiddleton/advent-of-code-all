package esm.aoc.y26.day07;

import java.util.List;

public record Equations(
    List<AtEquation> atEquations,
    List<FromEquation> fromEquations,
    List<BetweenEquation> betweenEquations
) {
}
