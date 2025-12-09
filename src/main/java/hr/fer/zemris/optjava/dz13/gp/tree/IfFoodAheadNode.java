package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public class IfFoodAheadNode extends FunctionNode {

    public IfFoodAheadNode() {
        this.children = new Node[2];
    }

    @Override
    public void execute(AntContext context) {
        if (context.isFoodAhead()) {
            this.getChild(0).execute(context);
        } else {
            this.getChild(1).execute(context);
        }
    }

    @Override
    public Node copy() {
        return new IfFoodAheadNode();
    }

    @Override
    public String getName() {
        return "IfFoodAhead";
    }
}
