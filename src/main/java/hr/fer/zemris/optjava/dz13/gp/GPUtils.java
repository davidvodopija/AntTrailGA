package hr.fer.zemris.optjava.dz13.gp;

import hr.fer.zemris.optjava.dz13.gp.tree.Node;

import java.util.List;
import java.util.Random;

public class GPUtils {
    public static <T> T pickRandom(List<T> collection, Random rand) {
        return collection.get(rand.nextInt(collection.size()));
    }

    public static Node pickRandomNode(Node root, Random rand) {
        if (root.countNodes() == 0) return root;

        int k = rand.nextInt(root.countNodes());
        return pick(root, k);
    }

    private static Node pick(Node node, int k) {
        if (k == 0) return node;
        k--;

        for (int i = 0; i < node.getNumberOfChildren(); ++i) {
            Node child = node.getChild(i);

            if (k < child.countNodes()) {
                return pick(child, k);
            } else {
                k -= child.countNodes();
            }
        }
        throw new RuntimeException("invalid pick");
    }

    public static Node copyTree(Node root) {
        Node rootCopy = root.copy();
        for (int i = 0; i < root.getNumberOfChildren(); ++i) {
            rootCopy.setChild(i, copyTree(root.getChild(i)));
        }
        return rootCopy;
    }

    public static boolean replaceNodeInTree(Node current, Node target, Node replacement) {
        for (int i = 0; i < current.getNumberOfChildren(); i++) {
            Node child = current.getChild(i);

            if (child == target) {
                current.setChild(i, replacement);
                return true;
            }

            if (replaceNodeInTree(child, target, replacement)) {
                return true;
            }
        }
        return false;
    }

    public static int calculateNodeDepth(Node root, Node target) {
        return calculateNodeDepth(root, target, 0);
    }

    public static int calculateNodeDepth(Node root, Node target, int depth) {
        if (root == target) {
            return depth;
        }
        int maxDepth = -1;
        for (int i = 0; i < root.getNumberOfChildren(); ++i) {
            Node child = root.getChild(i);
            maxDepth = Math.max(calculateNodeDepth(child, target, depth + 1), maxDepth);
        }
        return maxDepth;
    }
}
