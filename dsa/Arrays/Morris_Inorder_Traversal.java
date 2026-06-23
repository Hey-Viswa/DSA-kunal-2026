import java.util.ArrayList;
import java.util.List;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP089
 * Question: Morris Inorder Traversal
 * Companies: Amazon, Microsoft, Google, Meta, Adobe, Apple, Uber
 */
public class AP089_Morris_Inorder_Traversal {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Threaded Traversal)
     *
     * Use the rightmost node in left subtree as a temporary thread
     * to return back without a stack or recursion.
     */
    public static List<Integer> morrisInorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left == null) {
                res.add(curr.val);
                curr = curr.right;
            } else {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    res.add(curr.val);
                    curr = curr.right;
                }
            }
        }
        return res;
    }

    public static void solve() {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        System.out.println(morrisInorder(root));
    }
}
