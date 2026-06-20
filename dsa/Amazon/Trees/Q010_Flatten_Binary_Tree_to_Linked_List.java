/**
 * Sequence: 10
 * Company: AMAZON
 * Part: A
 * Topic: Trees
 * Problem: Flatten Binary Tree to Linked List
 */
public class Q010_Flatten_Binary_Tree_to_Linked_List {
    
    // FIX 1: Made Node class static so static methods can instantiate it
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node newNode(int key) {
        return new Node(key);
    }

    static void flatten(Node root) {
        while (root != null) {
            if (root.left != null) {
                Node current = root.left;
                while (current.right != null) {
                    current = current.right;
                }
                
                // Connect the rightmost node of left subtree to original right subtree
                current.right = root.right;
                
                // Move the left subtree to the right side
                root.right = root.left;
                root.left = null; // Clear the left pointer
            }
            // FIX 2: Move to root.right because root.left is now null
            root = root.right; 
        }
    }
}
