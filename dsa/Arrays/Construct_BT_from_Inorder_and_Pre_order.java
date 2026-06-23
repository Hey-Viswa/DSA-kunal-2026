import java.util.HashMap;
import java.util.Map;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP100
 * Question: Construct BT from Inorder & Pre order
 * Companies: Amazon, Microsoft, Google, Adobe, Bloomberg
 */
public class AP100_Construct_BT_from_Inorder_and_Pre_order {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Preorder Picks Root First)
     *
     * preorder: [3, 9, 20, 15, 7]
     * inorder : [9, 3, 15, 20, 7]
     * root = 3 (preorder[0])
     * split inorder around 3 -> left [9], right [15,20,7]
     */
    private static int preIndex;
    private static Map<Integer, Integer> inMap;

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length != inorder.length) {
            return null;
        }
        preIndex = 0;
        inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    private static TreeNode build(int[] preorder, int inStart, int inEnd) {
        if (inStart > inEnd) {
            return null;
        }
        int rootVal = preorder[preIndex++];
        TreeNode root = new TreeNode(rootVal);
        int split = inMap.get(rootVal);
        root.left = build(preorder, inStart, split - 1);
        root.right = build(preorder, split + 1, inEnd);
        return root;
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
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        TreeNode root = buildTree(preorder, inorder);
        printInorder(root);
        System.out.println();
    }
}
