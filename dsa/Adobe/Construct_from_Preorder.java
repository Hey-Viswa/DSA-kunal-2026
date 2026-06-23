/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP114
 * Question: Construct from Preorder
 * Companies: Amazon, Microsoft, Meta, Adobe, LinkedIn
 */
public class AP114_Construct_from_Preorder {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (BST from Preorder with Bounds)
     *
     * preorder: [8, 5, 1, 7, 10, 12]
     * bounds shrink as we build left (< root) then right (> root)
     */
    private static int index;

    public static TreeNode bstFromPreorder(int[] preorder) {
        index = 0;
        return build(preorder, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static TreeNode build(int[] preorder, long low, long high) {
        if (index >= preorder.length) {
            return null;
        }
        int val = preorder[index];
        if (val <= low || val >= high) {
            return null;
        }
        index++;
        TreeNode node = new TreeNode(val);
        node.left = build(preorder, low, val);
        node.right = build(preorder, val, high);
        return node;
    }

    private static void printInorder(TreeNode node) {
        if (node == null) {
            return;
        }
        printInorder(node.left);
        System.out.print(node.val + " ");
        printInorder(node.right);
    }

    public static void solve() {
        int[] preorder = {8, 5, 1, 7, 10, 12};
        TreeNode root = bstFromPreorder(preorder);
        printInorder(root);
        System.out.println();
    }
}
