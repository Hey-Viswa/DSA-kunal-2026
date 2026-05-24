import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP103
 * Question: Max Width of BT
 * Companies: Amazon, Microsoft, Google, Meta, Adobe, Oracle, Flipkart, WalmartLabs, eBay
 */
public class AP103_Max_Width_of_BT {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    static class Pair {
        TreeNode node;
        long idx;
        Pair(TreeNode node, long idx) {
            this.node = node;
            this.idx = idx;
        }
    }

    /*
     * VISUALIZATION (Indexing by Complete Tree)
     *
     * index root = 0
     * left = 2*i + 1, right = 2*i + 2
     * width at level = lastIndex - firstIndex + 1
     */
    public static int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        long maxWidth = 0;
        Deque<Pair> queue = new ArrayDeque<>();
        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {
            int size = queue.size();
            long min = queue.peek().idx;
            long first = 0;
            long last = 0;

            for (int i = 0; i < size; i++) {
                Pair pair = queue.remove();
                long idx = pair.idx - min;
                if (i == 0) {
                    first = idx;
                }
                if (i == size - 1) {
                    last = idx;
                }
                if (pair.node.left != null) {
                    queue.add(new Pair(pair.node.left, idx * 2 + 1));
                }
                if (pair.node.right != null) {
                    queue.add(new Pair(pair.node.right, idx * 2 + 2));
                }
            }
            maxWidth = Math.max(maxWidth, last - first + 1);
        }

        return (int) maxWidth;
    }

    public static void solve() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(3);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(9);
        System.out.println(widthOfBinaryTree(root));
    }
}
