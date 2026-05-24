/**
 * Sequence: 4
 * Company: AMAZON
 * Part: A
 * Topic: LinkedList
 * Problem: Intersection of Two Linked Lists
 */
public class Q004_Intersection_of_Two_Linked_Lists {
    public static Node intersect(Node l1, Node l2) {
        // TODO: implement
        if (l1 == null || l2 == null) {
            return null;
        }
        Node p1 = l1;
        Node p2 = l2;

        while (p1 != p2) {
            p1 = p1 == null ? l2 : p1.next;
            p2 = p2 == null ? l1 : p2.next;
        }
        return p1;

    }

    static Node newNode(int key) {
        Node temp = new Node();
        temp.val = key;
        temp.next = null;
        return temp;
    }

    static class Node {
        int val;
        Node next;
    }

    public static void main(String[] args) {

    }
}
