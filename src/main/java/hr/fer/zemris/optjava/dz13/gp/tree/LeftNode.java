package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public class LeftNode extends TerminalNode {
    @Override
    public void execute(AntContext context) {
        context.turnLeft();
    }

    @Override
    public Node copy() {
        return new LeftNode();
    }

    @Override
    public String getName() {
        return "Left";
    }
}
