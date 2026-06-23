/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP090
 * Question: Diameter
 * Companies: Amazon, Google, Meta, Adobe, Oracle, TCS, Visa
 */
public class AP090_Diameter {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Longest Path Through Node)
     *
     * diameter = max(leftHeight + rightHeight) across nodes
     * height counts edges from node to leaf
     */
    public static int diameterOfBinaryTree(TreeNode root) {
        int[] max = new int[1];
        height(root, max);
        return max[0];
    }

    private static int height(TreeNode node, int[] max) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left, max);
        int right = height(node.right, max);
        max[0] = Math.max(max[0], left + right);
        return Math.max(left, right) + 1;
    }

    public static void solve() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println(diameterOfBinaryTree(root));
    }
}
