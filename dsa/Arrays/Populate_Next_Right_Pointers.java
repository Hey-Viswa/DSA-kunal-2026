import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP112
 * Question: Populate Next Right Pointers
 * Companies: Amazon, Microsoft, Google, Adobe, Oracle
 */
public class AP112_Populate_Next_Right_Pointers {

    static class Node {
        int val;
        Node left, right, next;
        Node(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Level Links)
     *
     * Level order: connect each node to its immediate right neighbor.
     * Last node on a level points to null.
     */
    public static Node connect(Node root) {
        if (root == null) {
            return null;
        }

        Deque<Node> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            Node prev = null;
            for (int i = 0; i < size; i++) {
                Node curr = queue.remove();
                if (prev != null) {
                    prev.next = curr;
                }
                prev = curr;
                if (curr.left != null) {
                    queue.add(curr.left);
                }
                if (curr.right != null) {
                    queue.add(curr.right);
                }
            }
            if (prev != null) {
                prev.next = null;
            }
        }
        return root;
    }

    public static void solve() {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(7);
        connect(root);
        System.out.println(root.left.next.val);
    }
}
