package org.tui4j.widget;

import java.util.*;


public class NavMap {

    private FocusId focused;
    private Map<Integer, List<State.Focusable>> focusableTree;


    private NavMap(final State.Tree tree) {
        this.focusableTree = this.init(tree);
        this.focused = new FocusId(0, 0);
        Optional.ofNullable(this.focusableTree.get(this.focused.level))
                .ifPresent(focusableList -> focusableList.getFirst().focus());
    }

    public static NavMap from(final State.Tree tree) {
        return new NavMap(tree);
    }


    private Map<Integer, List<State.Focusable>> init(final State.Tree tree) {
        final HashMap<Integer, List<State.Focusable>> focusableTree = new HashMap<>();
        this.initInternal(focusableTree, tree, 0);
        return focusableTree;
    }

    private void initInternal(final HashMap<Integer, List<State.Focusable>> focusableTree, final State.Tree tree, final int level) {

        int nextLevel = level;
        if (tree.state() instanceof State.Focusable focusable) {
            focusableTree.putIfAbsent(level, new ArrayList<>());
            focusableTree.get(level).add(focusable);

            nextLevel++;
        }

        for (State.Tree child : tree.children()) {
            this.initInternal(focusableTree, child, nextLevel);
        }
    }


    public void jumpUp() {
        final FocusId candidateId = new FocusId(this.focused.level - 1, 0);
        if (!this.focusableTree.containsKey(candidateId.level)) {
            return;
        }

        this.focus(candidateId);
    }

    public void rotate() {

        final List<State.Focusable> focusableList = this.focusableTree.get(this.focused.level);

        FocusId candidateId = new FocusId(this.focused.level, this.focused.index + 1);
        if (candidateId.index >= focusableList.size()) {
            if (this.focusableTree.containsKey(candidateId.level + 1)) {
                candidateId = new FocusId(this.focused.level + 1, 0);
            } else {
                candidateId = new FocusId(candidateId.level, 0);
            }
        }

        this.focus(candidateId);
    }

    private void focus(final FocusId id) {
        this.get(this.focused).unfocus();
        this.get(id).focus();
        this.focused = id;
    }


    // TODO: Improve this
    public void reconcile(final State.Tree tree) {
        this.get(this.focused).unfocus();

        final NavMap navMap = new NavMap(tree);
        this.focusableTree = navMap.focusableTree;
        this.focused = navMap.focused;

    }

    private State.Focusable get(final FocusId id) {
        return this.focusableTree.get(id.level)
                .get(id.index);
    }

    private record FocusId(int level, int index) {

    }
}
