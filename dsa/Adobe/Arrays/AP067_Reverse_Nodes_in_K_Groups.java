/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP067
 * Question: Reverse Nodes in K Groups
 * Companies: Amazon, Microsoft, Google, Meta, Adobe, Apple, Uber, TCS, DEShaw, Zepto
 */
public class AP067_Reverse_Nodes_in_K_Groups {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    /*
     * VISUALIZATION (Reverse by Groups)
     *
     * 1 -> 2 -> 3 -> 4 -> 5, k = 2
     * groups: (1,2) (3,4) (5)
     * result: 2 -> 1 -> 4 -> 3 -> 5
     */
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            ListNode kth = getKth(groupPrev, k);
            if (kth == null) {
                break;
            }
            ListNode groupNext = kth.next;

            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            ListNode newGroupHead = kth;
            ListNode newGroupTail = groupPrev.next;
            groupPrev.next = newGroupHead;
            groupPrev = newGroupTail;
        }

        return dummy.next;
    }

    private static ListNode getKth(ListNode start, int k) {
        ListNode curr = start;
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }

    private static ListNode buildList(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int val : vals) {
            tail.next = new ListNode(val);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) {
                sb.append(" -> ");
            }
            head = head.next;
        }
        return sb.toString();
    }

    public static void solve() {
        int[] vals = {1, 2, 3, 4, 5};
        ListNode head = buildList(vals);
        head = reverseKGroup(head, 2);
        System.out.println(listToString(head));
    }
}
