/**
 * Sequence: 22
 * Company: AMAZON
 * Part: B
 * Topic: Trees
 * Problem: All Nodes Distance K from Binary Tree
 */
public class Q022_All_Nodes_Distance_K_from_Binary_Tree {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }

    // Print all nodes at distance k below a given node
    void printNodesAtDistance(Node root, int k) {
        if (root == null || k < 0) return;

        if (k == 0) {
            System.out.println(root.data);
            return;
        }

        printNodesAtDistance(root.left, k - 1);
        printNodesAtDistance(root.right, k - 1);
    }

    // Find target and print nodes at distance k from it
    // Returns distance from current node to target (-1 if not found)
    int printKDistant(Node root, Node target, int k) {
        if (root == null) return -1;

        if (root == target) {
            // Found target - print nodes k distance below
            printNodesAtDistance(root, k);
            return 0;
        }

        // Search in left subtree
        int leftDist = printKDistant(root.left, target, k);
        if (leftDist != -1) {
            if (leftDist + 1 == k) {
                System.out.println(root.data);
            } else {
                // Print nodes in right subtree
                printNodesAtDistance(root.right, k - leftDist - 2);
            }
            return leftDist + 1;
        }

        // Search in right subtree
        int rightDist = printKDistant(root.right, target, k);
        if (rightDist != -1) {
            if (rightDist + 1 == k) {
                System.out.println(root.data);
            } else {
                // Print nodes in left subtree
                printNodesAtDistance(root.left, k - rightDist - 2);
            }
            return rightDist + 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        Q022_All_Nodes_Distance_K_from_Binary_Tree sol = new Q022_All_Nodes_Distance_K_from_Binary_Tree();

        Node root = new Node(3);
        root.left = new Node(5);
        root.right = new Node(1);
        root.left.left = new Node(6);
        root.left.right = new Node(2);
        root.right.left = new Node(0);
        root.right.right = new Node(8);
        root.left.right.left = new Node(7);
        root.left.right.right = new Node(4);

        Node target = root.left;
        int k = 2;
        sol.printKDistant(root, target, k);
    }
}
