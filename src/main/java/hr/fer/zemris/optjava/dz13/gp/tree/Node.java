package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.simulation.AntContext;

public interface Node {
    void execute(AntContext context);

    int getNumberOfChildren();
    Node getChild(int index);
    void setChild(int index, Node child);

    int countNodes();
    int getDepth();

    Node copy();

    String getName();
}
