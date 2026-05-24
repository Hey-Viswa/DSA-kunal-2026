/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP101
 * Question: Construct BT from Inorder & Post order
 * Companies: Amazon, Microsoft, Google, Meta, Adobe, Oracle, Apple, Myntra
 */

import java.util.HashMap;
import java.util.Map;

public class AP101_Construct_BT_from_Inorder_and_Post_order {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Postorder Picks Root Last)
     *
     * inorder  : [9, 3, 15, 20, 7]
     * postorder: [9, 15, 7, 20, 3]
     * root = 3 (postorder last)
     * split inorder around 3 -> left [9], right [15,20,7]
     * build right first because postorder ends with right subtree
     */
    private static int postIndex;
    private static Map<Integer, Integer> inMap;

    public static TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || postorder == null || inorder.length != postorder.length) {
            return null;
        }
        postIndex = postorder.length - 1;
        inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return build(inorder, postorder, 0, inorder.length - 1);
    }

    private static TreeNode build(int[] inorder, int[] postorder, int inStart, int inEnd) {
        if (inStart > inEnd) {
            return null;
        }
        int rootVal = postorder[postIndex--];
        TreeNode root = new TreeNode(rootVal);
        int split = inMap.get(rootVal);
        root.right = build(inorder, postorder, split + 1, inEnd);
        root.left = build(inorder, postorder, inStart, split - 1);
        return root;
    }

    private static void printPostorder(TreeNode node) {
        if (node == null) {
            return;
        }
        printPostorder(node.left);
        printPostorder(node.right);
        System.out.print(node.val + " ");
    }

    public static void main(String[] args) {
        int[] inorder = {9, 3, 15, 20, 7};
        int[] postorder = {9, 15, 7, 20, 3};

        TreeNode root = buildTree(inorder, postorder);
        printPostorder(root);
        System.out.println();
    }
}
