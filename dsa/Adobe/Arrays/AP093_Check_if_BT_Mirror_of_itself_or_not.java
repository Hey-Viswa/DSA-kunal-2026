/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP093
 * Question: Check if BT Mirror of itself or not (Symmetric Tree)
 * Companies: Amazon, Microsoft, Google, Meta, Adobe, Apple, LinkedIn
 */

/*
 * ❓ THE QUESTION:
 * Is this tree a "Symmetric Tree"? 
 * Meaning, if you put a mirror right down the center of the root, 
 * does the left side match the reflection of the right side?
 *
 * 🟢 THE "MIRROR" PATTERN:
 * To be a mirror, we compare two nodes (t1 and t2) from opposite sides:
 * 1. Their values must be equal.
 * 2. t1's LEFT must match t2's RIGHT (The "Outer" edges).
 * 3. t1's RIGHT must match t2's LEFT (The "Inner" edges).
 * 
 * 🏗️ VISUALIZATION:
 *          1          <-- Root (Center)
 *        /   \
 *       2     2       <-- Compare t1 and t2 (Mirror Level 1)
 *      / \   / \
 *     3   4 4   3     <-- Cross-compare: (3 vs 3) and (4 vs 4)
 *    (A) (B)(B) (A)
 * 
 * 🛑 HOW BASE CASES WORK:
 * - (t1 == null && t2 == null): Both pointers reached the end. Match! -> return true.
 * - (t1 == null || t2 == null): One side has a node, the other doesn't. Mismatch! -> return false.
 * - (t1.val != t2.val): Both exist, but values are different. Mismatch! -> return false.
 */

public class AP093_Check_if_BT_Mirror_of_itself_or_not {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
            this.left = this.right = null;
        }
    }

    /**
     * Entry Point: The Gatekeeper
     */
    public static boolean isSymmetric(TreeNode root) {
        // Step 1: An empty tree is symmetric
        if (root == null) {
            return true;
        }
        // Step 2: Start the mirror check on the two children
        return isMirror(root.left, root.right);
    }

    /**
     * Helper Function: The Mirror Engine
     */
    private static boolean isMirror(TreeNode t1, TreeNode t2) {
        // Base Case 1: Both reached the end together (Perfect match)
        if (t1 == null && t2 == null) {
            return true;
        }
        
        // Base Case 2: Only one reached the end (Asymmetry)
        if (t1 == null || t2 == null) {
            return false;
        }
        
        // Base Case 3: Values don't match (Mismatch)
        if (t1.val != t2.val) {
            return false;
        }

        // RECURSION: 
        // 1. Check Outer Edges: t1.left vs t2.right
        // 2. Check Inner Edges: t1.right vs t2.left
        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }

    public static void main(String[] args) {
        // Build the symmetric tree from the visualization above
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);

        System.out.println(">>> IS THE TREE SYMMETRIC? " + isSymmetric(root));
    }
}
