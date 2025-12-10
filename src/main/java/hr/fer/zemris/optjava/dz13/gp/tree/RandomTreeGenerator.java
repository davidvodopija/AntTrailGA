package hr.fer.zemris.optjava.dz13.gp.tree;

import hr.fer.zemris.optjava.dz13.config.Config;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomTreeGenerator {

    private final Config config;
    private final Random rand;

    private final List<Node> functionNodes;
    private final List<Node> terminalNodes;
    private final List<Node> allNodes;

    public RandomTreeGenerator(Config config, Random rand) {
        this.config = config;
        this.rand = rand;

        this.functionNodes = new ArrayList<>();
        initializeFunctionNodes();

        this.terminalNodes = new ArrayList<>();
        initializeTerminalNodes();

        this.allNodes = new ArrayList<>();
        initializeAllNodes();
    }

    private void initializeFunctionNodes() {
        this.functionNodes.add(new IfFoodAheadNode());
        this.functionNodes.add(new Prog2Node());
        this.functionNodes.add(new Prog3Node());
    }

    private void initializeTerminalNodes() {
        this.terminalNodes.add(new MoveNode());
        this.terminalNodes.add(new LeftNode());
        this.terminalNodes.add(new RightNode());
    }

    private void initializeAllNodes() {
        this.allNodes.addAll(this.functionNodes);
        this.allNodes.addAll(this.terminalNodes);
    }


    public List<Node> generateRampedHalfAndHalf(int numTrees) {
        List<Node> rampedHalfAndHalf = new ArrayList<>();
        int numDepths = config.maxTreeInitializationDepth() - 1;

        // Sanity check for correct config as these numbers have to be divisible
        // to get expected result
        assert numTrees % (numDepths * 2) == 0;

        for (int depth = 2; depth <= config.maxTreeInitializationDepth(); ++depth) {

            // FIll half with full trees
            for (int i = 0; i < numTrees / numDepths * 2; ++i) {
                rampedHalfAndHalf.add(generateTree(depth, true));
            }

            // Half with grow trees
            for (int i = 0; i < numTrees / numDepths * 2; ++i) {
                rampedHalfAndHalf.add(generateTree(depth, false));
            }
        }

        return rampedHalfAndHalf;
    }

    private Node generateTree(int depth, boolean full) {
        if (depth <= 0) {
            return pickRandomNode(terminalNodes);
        }

        Node root;

        if (full) {
            root = pickRandomNode(functionNodes);
        } else {
            root = pickRandomNode(allNodes);
        }

        for (int i = 0; i < root.getNumberOfChildren(); ++i) {
            root.setChild(i, generateTree(depth - 1, full));
        }

        return root;
    }

    private Node pickRandomNode(List<Node> candidates) {
        return candidates.get(rand.nextInt(candidates.size())).copy();
    }
}
