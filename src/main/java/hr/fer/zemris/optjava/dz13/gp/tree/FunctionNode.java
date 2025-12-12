package hr.fer.zemris.optjava.dz13.gp.tree;

public abstract class FunctionNode implements Node {

    protected Node[] children;

    @Override
    public int getNumberOfChildren() {
        if (children == null) {
            throw new NullPointerException("Children is null!");
        }

        return children.length;
    }

    @Override
    public Node getChild(int index) {
        if (children == null) {
            throw new NullPointerException("Children is null!");
        }
        if (index < 0 || index >= children.length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + children.length);
        }

        return children[index];
    }

    @Override
    public void setChild(int index, Node child) {
        if (children == null) {
            throw new NullPointerException("Children is null!");
        }
        if (index < 0 || index >= children.length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + children.length);
        }

        children[index] = child;
    }

    @Override
    public int countNodes() {
        if (children == null) {
            throw new NullPointerException("Children is null!");
        }

        int sum = 1;
        for (Node child : children) {
            sum += child.countNodes();
        }

        return sum;
    }

    @Override
    public int getHeight() {
        if (children == null) {
            throw new NullPointerException("Children is null!");
        }

        int maxHeight = 0;
        for (Node child : children) {
            maxHeight = Math.max(child.getHeight(), maxHeight);
        }

        return maxHeight + 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getName());
        sb.append("(");
        for (int i = 0; i < children.length; i++) {
            sb.append(children[i].toString());
            if (i < children.length - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
