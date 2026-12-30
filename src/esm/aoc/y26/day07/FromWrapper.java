package esm.aoc.y26.day07;

/**
 * m * Y = X + n
 */
public class FromWrapper {

    private final FromEquation from;
    private final long multiplier;

    public FromWrapper(FromEquation from, long multiplier) {
        this.from = from;
        this.multiplier = multiplier;
    }

    public FromWrapper(FromEquation from) {
        this.from = from;
        this.multiplier = 1;
    }

    public void resolve(final Resolver resolver, final ResolvedVariable variable) {
        if (from.x().equals(variable.name())) {
            // m * Y = X + n
            // => Y = (value + n) / m.
            long top = variable.value() + from.distance();
            if (top % multiplier != 0) {
                throw new IllegalStateException();
            }
            long resolvedValue = top / multiplier;
            resolver.resolve(this, new ResolvedVariable(from.y(), resolvedValue));
        }
        if (from.y().equals(variable.name())) {
            // m * Y = X + n
            // => X = (m * value) - n
            long resolvedValue = (multiplier * variable.value()) - from.distance();
            resolver.resolve(this, new ResolvedVariable(from.x(), resolvedValue));
        }
    }

}
