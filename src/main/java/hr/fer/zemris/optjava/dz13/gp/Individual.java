package hr.fer.zemris.optjava.dz13.gp;

import hr.fer.zemris.optjava.dz13.gp.tree.Node;

public class Individual implements Comparable<Individual> {
    private final Node root;
    private double fitness;

    private final int nodeCount;
    private final int height;

    public Individual(Node root) {
        this.root = root;

        nodeCount = root.countNodes();
        height = root.getHeight();
    }

    public double getFitness() {
        return fitness;
    }

    public Node getRoot() {
        return root;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    // Height of root == depth of leaf
    public boolean isValid(int maxDepth, int maxNodeCount) {
        return this.height <= maxDepth && this.nodeCount <= maxNodeCount;
    }

    @Override
    public int compareTo(Individual o) {
        return Double.compare(this.fitness, o.fitness);
    }
}
