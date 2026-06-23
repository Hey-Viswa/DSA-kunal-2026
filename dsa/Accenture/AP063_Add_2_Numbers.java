import java.math.BigInteger;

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
 *    Read least-significant-first:  342 + 465 = 807  ->  7 -> 0 -> 8
 *
 * 🔱 THE SENTINEL PROTOCOL:
 * 1. Dummy Node: The Anchor (Avoids "First Node" null-checks).
 * 2. Unified Loop: "while(l1 || l2 || carry)" (Catches final digits + overflow).
 * 3. Zero-Padding: "l1 != null ? l1.val : 0" (Handles unequal list lengths).
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute  : list -> BigInteger -> add -> rebuild list) : O(n) time, O(n) space
 *  - APPROACH 2 (Optimal: dummy node + carry, unified single pass)   : O(n) time, O(1) aux space
 */

public class AP063_Add_2_Numbers {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (list -> BigInteger -> add -> rebuild list)
     * ---------------------------------------------------------------------
     * Digits are stored least-significant-first, so walk each list building
     * its numeric value with an increasing place-value (1, 10, 100, ...).
     * Add the two BigIntegers, then peel off the sum's digits one-by-one
     * (sum % 10) to rebuild a fresh least-significant-first ListNode chain.
     * Dead simple and correct, but it betrays the spirit of the problem:
     * it materializes the whole number instead of streaming digit-by-digit.
     *
     * Time: O(n)   Space: O(n)  (BigInteger value + new result list)
     * ===================================================================== */
    public ListNode addTwoNumbersBrute(ListNode l1, ListNode l2) {
        // Step 1: Collapse each least-significant-first list into a BigInteger.
        BigInteger a = listToBigInteger(l1);
        BigInteger b = listToBigInteger(l2);

        // Step 2: Plain arithmetic — no carry bookkeeping needed.
        BigInteger total = a.add(b);

        // Step 3: Re-explode the sum back into a least-significant-first list.
        return bigIntegerToList(total);
    }

    // Read digits ones-first: val = d0 + d1*10 + d2*100 + ...
    private BigInteger listToBigInteger(ListNode head) {
        BigInteger value = BigInteger.ZERO;
        BigInteger place = BigInteger.ONE;        // 1, 10, 100, ...
        BigInteger ten = BigInteger.TEN;
        for (ListNode node = head; node != null; node = node.next) {
            value = value.add(BigInteger.valueOf(node.val).multiply(place));
            place = place.multiply(ten);
        }
        return value;
    }

    // Emit digits ones-first: 807 -> 7 -> 0 -> 8 (and 0 -> a single "0" node).
    private ListNode bigIntegerToList(BigInteger value) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        BigInteger ten = BigInteger.TEN;
        if (value.equals(BigInteger.ZERO)) {
            return new ListNode(0);               // edge case: 0 + 0 = 0
        }
        while (value.signum() > 0) {
            BigInteger[] qr = value.divideAndRemainder(ten); // [quotient, digit]
            curr.next = new ListNode(qr[1].intValue());      // remainder = next digit
            curr = curr.next;
            value = qr[0];
        }
        return dummy.next;
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (dummy node + carry, unified single pass) -> O(n)
     * ---------------------------------------------------------------------
     * THE GOLD STANDARD for interviews: O(1) auxiliary space (just a carry).
     * Stream the two lists in lockstep, adding digit + digit + carry, writing
     * sum % 10 to a new node and forwarding sum / 10 as the next carry.
     * ===================================================================== */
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
     * APPROACH 2 (BONUS): RECURSIVE (THE DELEGATOR)
     * Same optimal idea, demonstrates functional depth.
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
        System.out.println(">> AP063: Add 2 Numbers — Brute vs Optimal (same input)\n");
        AP063_Add_2_Numbers solution = new AP063_Add_2_Numbers();

        // 342 (2-4-3) + 465 (5-6-4) = 807 (7-0-8)
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));

        System.out.print("Input L1: "); printList(l1);
        System.out.print("Input L2: "); printList(l2);

        System.out.println("\n[Approach 1: Brute Force — BigInteger]");
        printList(solution.addTwoNumbersBrute(l1, l2));

        System.out.println("\n[Approach 2: Optimal — Iterative carry]");
        printList(solution.addTwoNumbers(l1, l2));

        System.out.println("\n[Approach 2 (Bonus): Optimal — Recursive carry]");
        printList(solution.addTwoNumbersRecursive(l1, l2));
    }
}
