package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public class Prog2Node extends FunctionNode {

    public Prog2Node() {
        this.children = new Node[2];
    }

    @Override
    public void execute(AntContext context) {
        this.getChild(0).execute(context);
        this.getChild(1).execute(context);
    }

    @Override
    public Node copy() {
        return new  Prog2Node();
    }

    @Override
    public String getName() {
        return "Prog2";
    }
}
