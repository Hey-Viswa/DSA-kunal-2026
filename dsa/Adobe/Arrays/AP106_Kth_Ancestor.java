import java.util.ArrayList;
import java.util.List;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP106
 * Question: Kth Ancestor
 * Companies: Amazon, Google, Meta, Adobe, Atlassian, Salesforce
 */
public class AP106_Kth_Ancestor {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Path to Target)
     *
     * path: root -> ... -> target
     * kth ancestor is at index path.size() - k - 1
     */
    public static int kthAncestor(TreeNode root, int k, int target) {
        List<TreeNode> path = new ArrayList<>();
        if (!findPath(root, target, path)) {
            return -1;
        }
        int idx = path.size() - k - 1;
        return idx >= 0 ? path.get(idx).val : -1;
    }

    private static boolean findPath(TreeNode node, int target, List<TreeNode> path) {
        if (node == null) {
            return false;
        }
        path.add(node);
        if (node.val == target) {
            return true;
        }
        if (findPath(node.left, target, path) || findPath(node.right, target, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    public static void solve() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println(kthAncestor(root, 2, 5));
    }
}
