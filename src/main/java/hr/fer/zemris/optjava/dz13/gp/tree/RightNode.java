package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public class RightNode extends TerminalNode {
    @Override
    public void execute(AntContext context) {
        context.turnRight();
    }

    @Override
    public Node copy() {
        return new RightNode();
    }

    @Override
    public String getName() {
        return "Right";
    }
}
