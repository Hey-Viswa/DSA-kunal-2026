/**
 * Problem: AP063 - Add 2 Numbers
 * Category: Linked List
 * Status: COMPLETED (Interview Ready)
 * 
 * 🧠 THE VISUALIZATION (Elementary Math Simulation):
 * 
 *    Position:      (Ones)    (Tens)    (Hundreds)   (Extra)
 *                     |         |          |          |
 *    List 1 (l1):     2  ---->  4  ---->   3          null
 *    List 2 (l2):   + 5  ---->  6  ---->   4          null
 *    -------------------------------------------------------
 *    Carry (Accountant): [0]       [1]        [0]        [0]
 *    -------------------------------------------------------
 *    Sum:             7         10         8
 *    Node (%10):      7          0         8          (Digit kept)
 *    Carry (/10):     0          1         0          (Carried forward)
 * 
 * 🔱 THE SENTINEL PROTOCOL:
 * 1. Dummy Node: The Anchor (Avoids "First Node" null-checks).
 * 2. Unified Loop: "while(l1 || l2 || carry)" (Catches final digits + overflow).
 * 3. Zero-Padding: "l1 != null ? l1.val : 0" (Handles unequal list lengths).
 */

public class AP063_Add_2_Numbers {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /**
     * APPROACH 1: ITERATIVE (THE GOLD STANDARD)
     * Best for interviews: Memory efficient O(1) auxiliary space.
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Step 1: Initialize the Anchor (Dummy) and the Moving Hand (curr)
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0; // The "Accountant" tracking overflow

        // Step 2: The Unified Loop (Runs as long as there is data or a carry)
        while (l1 != null || l2 != null || carry != 0) {
            
            // Step 3: Zero-Padding (Treat empty spaces as 0)
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;
            
            // Step 4: Elementary Addition
            int sum = carry + x + y;
            carry = sum / 10; // Extract carry (tens place)
            
            // Step 5: Create Result Node
            curr.next = new ListNode(sum % 10); // Extract digit (ones place)
            curr = curr.next; // Move pen to next column
            
            // Step 6: Move input fingers forward safely
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        // Step 7: Return everything after the dummy (The real head)
        return dummy.next;
    }

    /**
     * APPROACH 2: RECURSIVE (THE DELEGATOR)
     * Demonstrates functional depth.
     */
    public ListNode addTwoNumbersRecursive(ListNode l1, ListNode l2) {
        return add(l1, l2, 0); // Start the ignition
    }

    private ListNode add(ListNode l1, ListNode l2, int carry) {
        // Base Case: If no digits left and no carry, stop.
        if (l1 == null && l2 == null && carry == 0) {
            return null;
        }

        // 1. Current Position Sum
        int sum = carry + (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0);
        
        // 2. Create Node for current digit
        ListNode result = new ListNode(sum % 10);
        
        // 3. Delegate the "next" digits to recursion
        result.next = add(
            (l1 != null ? l1.next : null),
            (l2 != null ? l2.next : null),
            sum / 10
        );
        
        return result;
    }

    public static void printList(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + (temp.next != null ? " -> " : ""));
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println(">> AP063: Add 2 Numbers - Dual Approach Verified.");
        AP063_Add_2_Numbers solution = new AP063_Add_2_Numbers();

        // 342 (2-4-3) + 465 (5-6-4) = 807 (7-0-8)
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));

        System.out.print("Input L1: "); printList(l1);
        System.out.print("Input L2: "); printList(l2);
        
        System.out.println("\n[Running Iterative]");
        printList(solution.addTwoNumbers(l1, l2));

        System.out.println("\n[Running Recursive]");
        printList(solution.addTwoNumbersRecursive(l1, l2));
    }
}
