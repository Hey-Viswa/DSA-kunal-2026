/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP057
 * Question: Merge 2 Sorted LL
 * Companies: Amazon, Microsoft, Oracle, Flipkart, Samsung, Zoho, MakeMyTrip,
 * Synopsys, Brocade, Belzabar, OATSSystems, FactSet
 */
public class AP057_Merge_2_Sorted_LL {
    public static Node Merge(Node l1, Node l2) {
        if (l1 == null) {
            return l2;
        }
        if (l2 == null) {
            return l1;
        }
        
        Node dummy = new Node(0);
        Node current = dummy;
        
        while (l1 != null && l2 != null) {
            if (l1.data <= l2.data) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }
            current = current.next;
        }
        
        if (l1 != null) {
            current.next = l1;
        } else {
            current.next = l2;
        }
        
        return dummy.next;
    }

    public static void main(String[] args) {
        // Example usage
        Node a1 = new Node(1);
        a1.next = new Node(3);
        a1.next.next = new Node(5);

        Node b1 = new Node(2);
        b1.next = new Node(4);
        b1.next.next = new Node(6);

        Node merged = Merge(a1, b1);
        printList(merged);
    }

    private static void printList(Node head) {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.data);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        System.out.println(sb.toString());
    }

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
}
