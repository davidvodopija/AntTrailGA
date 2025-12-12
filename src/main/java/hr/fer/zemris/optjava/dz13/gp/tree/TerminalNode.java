package hr.fer.zemris.optjava.dz13.gp.tree;

public abstract class TerminalNode implements Node {
    @Override
    public int getNumberOfChildren() {
        return 0;
    }

    @Override
    public Node getChild(int index) {
        throw new NullPointerException("Terminal nodes dont have children");
    }

    @Override
    public void setChild(int index, Node node) {
        throw new NullPointerException("Terminal nodes dont have children");
    }

    @Override
    public int countNodes() {
        return 1;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public String toString() {
        return this.getName();
    }
}
