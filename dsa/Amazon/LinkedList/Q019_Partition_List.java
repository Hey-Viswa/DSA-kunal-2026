/**
 * Sequence: 19
 * Company: AMAZON
 * Part: B
 * Topic: LinkedList
 * Problem: Partition List
 */
public class Q019_Partition_List {
    static class Node {
        int val;
        Node next;
    }

    static Node newNode(int key) {
        Node temp = new Node();
        temp.val = key;
        temp.next = null;
        return temp;
    }

    public static Node partition(Node head, int x) {
        Node before_head = newNode(0);
        Node before = before_head;
        Node after_head = newNode(0);
        Node after = after_head;

        while (head != null) {
            if (head.val < x) {
                before.next = head;
                before = before.next;
            } else {
                after.next = head;
                after = after.next;
            }
            head = head.next;
        }
        after.next = null;
        before.next = after_head.next;
        return before_head.next;
    }

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.val + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

    }
}
