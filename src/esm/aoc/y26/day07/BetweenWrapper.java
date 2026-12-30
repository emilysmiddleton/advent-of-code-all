package esm.aoc.y26.day07;

public class BetweenWrapper {

    private final BetweenEquation between;

    public BetweenWrapper(BetweenEquation between) {
        this.between = between;
    }

    public void resolve(final Resolver resolver, final ResolvedVariable variable) {
        if (between.x().equals(variable.name())) {
            // Z is between X and Y => 2Z = X + Y
            // => 2Z = value + Y
            // => 2Z is value from Y
            final var from = new FromEquation(between.z(), between.y(), variable.value());
            resolver.resolve(this, new FromWrapper(from, 2));
        }
        if (between.y().equals(variable.name())) {
            // Z is between X and Y => 2Z = X + Y
            // => 2Z = value + X
            // => 2Z is value from X
            final var from = new FromEquation(between.z(), between.x(), variable.value());
            resolver.resolve(this, new FromWrapper(from, 2));
        }
        if (between.z().equals(variable.name())) {
            // Z is between X and Y => 2Z = X + Y
            // => 2 * value = X + Y
            // => -X = Y - (2 * value)
            final var from = new FromEquation(between.x(), between.y(), -2 * variable.value());
            resolver.resolve(this, new FromWrapper(from, -1));
        }
    }
}
