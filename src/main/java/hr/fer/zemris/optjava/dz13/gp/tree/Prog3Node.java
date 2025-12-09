package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public class Prog3Node extends FunctionNode{

    public Prog3Node() {
        this.children = new Node[3];
    }

    @Override
    public void execute(AntContext context) {
        this.getChild(0).execute(context);
        this.getChild(1).execute(context);
        this.getChild(2).execute(context);
    }

    @Override
    public Node copy() {
        return new  Prog3Node();
    }

    @Override
    public String getName() {
        return "Prog3";
    }
}
