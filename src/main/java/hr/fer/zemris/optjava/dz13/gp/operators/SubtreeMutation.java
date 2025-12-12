package hr.fer.zemris.optjava.dz13.gp.operators;

import hr.fer.zemris.optjava.dz13.gp.GPUtils;
import hr.fer.zemris.optjava.dz13.gp.Individual;
import hr.fer.zemris.optjava.dz13.gp.tree.Node;
import hr.fer.zemris.optjava.dz13.gp.tree.RandomTreeGenerator;

import java.util.Random;

public class SubtreeMutation implements MutationStrategy {

    private final Random rand;
    private final RandomTreeGenerator treeGenerator;
    private final int maxDepth;

    public SubtreeMutation(Random rand, RandomTreeGenerator randomTreeGenerator, int maxDepth) {
        this.rand = rand;
        this.treeGenerator = randomTreeGenerator;
        this.maxDepth = maxDepth;
    }

    @Override
    public Individual mutate(Individual ind) {
        Node cp = GPUtils.copyTree(ind.getRoot());

        Node mPoint = GPUtils.pickRandomNode(cp, rand);

        int depthDiff = maxDepth - GPUtils.calculateNodeDepth(cp, mPoint);
        Node newSubtree;

        if (depthDiff <= 1) {
            newSubtree = treeGenerator.generateTree(0, false);
        } else {
            newSubtree = treeGenerator.generateTree(rand.nextInt(1, depthDiff), false);
        }

        if (mPoint == cp) {
            return new Individual(newSubtree);
        }

        GPUtils.replaceNodeInTree(cp, mPoint, newSubtree);
        return new Individual(cp);
    }
}
