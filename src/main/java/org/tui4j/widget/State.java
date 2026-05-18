package org.tui4j.widget;


import org.tui4j.Widget;

import java.util.List;

public interface State {



    interface Focusable extends State {

        boolean isFocused();

        void focus();

        void unfocus();
    }


    class Tree {

        // TODO: Use for reconciliation
        private Class<?> id;
        private State state;
        private List<Tree> children;

        public Tree(Class<?> id, State state, List<Tree> children) {
            this.id = id;
            this.state = state;
            this.children = children;
        }


        public List<Tree> children() {
            return this.children;
        }

        public State state() {
            return this.state;
        }


        //  TODO: Reconcile with the widget to avoid rebuild entire Tree.
        public <M> boolean reconcile(Widget<M> widget) {

            if (this.id.equals(widget.id())) {
                // TODO: Improve this
                if (this.children.size() == widget.children().size()) {
                    boolean reconciled = false;
                    for (int childIdx = 0; childIdx < this.children.size(); childIdx++) {
                        reconciled |= this.children.get(childIdx)
                                .reconcile(widget.children().get(childIdx));
                    }

                    return reconciled;
                } else {
                    final Tree newTree = widget.tree();
                    this.children = newTree.children;
                    return true;
                }

            } else {
                final Tree newTree = widget.tree();
                this.id = newTree.id;
                this.state = newTree.state;
                this.children = newTree.children;
                return true;
            }


        }

    }
}
