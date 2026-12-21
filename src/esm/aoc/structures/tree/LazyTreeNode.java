package esm.aoc.structures.tree;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LazyTreeNode<State> implements TreeNode<State> {

    private final State state;
    private final Function<State, List<State>> childFunction;
    private List<TreeNode<State>> children = null;
    private final boolean store;

    public LazyTreeNode(Function<State, List<State>> childFunction, State state) {
        this(childFunction, state, true);
    }

    public LazyTreeNode(Function<State, List<State>> childFunction, State state, final boolean store) {
        this.childFunction = childFunction;
        this.state = state;
        this.store = store;
    }

    @Override
    public List<TreeNode<State>> children() {
        if (children != null) {
            return children;
        }
        final List<TreeNode<State>> next = childFunction.apply(state)
            .stream()
            .map(s -> new LazyTreeNode<>(childFunction, s, store))
            .collect(Collectors.toList());
        if (store) {
            children = next;
        }
        return next;
    }

    @Override
    public State state() {
        return state;
    }
}
