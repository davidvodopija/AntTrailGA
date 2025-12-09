package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public class MoveNode extends TerminalNode {

    @Override
    public void execute(AntContext context) {
        context.move();
    }

    @Override
    public Node copy() {
        return new  MoveNode();
    }

    @Override
    public String getName() {
        return "Move";
    }
}
