package hr.fer.zemris.optjava.dz13.gp.operators;

import hr.fer.zemris.optjava.dz13.gp.GPUtils;
import hr.fer.zemris.optjava.dz13.gp.Individual;
import hr.fer.zemris.optjava.dz13.gp.tree.Node;

import java.util.Random;

public class SubtreeCrossover implements CrossoverStrategy {

    private final Random rand;

    public SubtreeCrossover(Random rand) {
        this.rand = rand;
    }

    @Override
    public Individual crossover(Individual parent1, Individual parent2) {
        Node p1 = GPUtils.copyTree(parent1.getRoot());
        Node p2 = GPUtils.copyTree(parent2.getRoot());

        Node x1 = GPUtils.pickRandomNode(p1, rand);
        Node x2 = GPUtils.pickRandomNode(p2, rand);

        if (x1 == p1) {
            return new Individual(x2);
        }

        if (!GPUtils.replaceNodeInTree(p1, x1, x2)) {
            throw new RuntimeException("cannot replace node in tree");
        }

        return new Individual(p1);
    }
}
