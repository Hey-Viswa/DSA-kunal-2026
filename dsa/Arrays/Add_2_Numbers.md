# AP063 — Add 2 Numbers

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Accenture, Amazon, Google, Joshtechnology, Meta, Microsoft, Oracle, Tcs, Tejasnetwork
> **LeetCode:** [add-two-numbers](https://leetcode.com/problems/add-two-numbers/)
> **Status:** ✅ DONE · **Last solved:** 5/15/26 · **Revision 1:** PENDING

You are given two non-empty linked lists representing two non-negative integers. The
digits are stored in **reverse order** (least-significant digit first) and each node
holds a single digit. Add the two numbers and return the sum as a linked list, again
**least-significant digit first**.

---

## 🧠 Visualization

Lists are read ones-first. Walk both in lockstep, add `digit + digit + carry`, write
`sum % 10` to the output node and carry `sum / 10` into the next column.

| Step | l1.val | l2.val | carry-in | sum | node (`sum%10`) | carry-out (`sum/10`) | Result so far |
|------|--------|--------|----------|-----|-----------------|----------------------|---------------|
| Ones | `2`    | `5`    | `0`      | `7` | **7**           | `0`                  | `7`           |
| Tens | `4`    | `6`    | `0`      | `10`| **0**           | `1`                  | `7 -> 0`      |
| Hund | `3`    | `4`    | `1`      | `8` | **8**           | `0`                  | `7 -> 0 -> 8` |
| End  | –      | –      | `0`      | –   | –               | –                    | `7 -> 0 -> 8` |

**Protocol**
- Dummy node anchors the result so there are no "first node" null-checks.
- Unified loop runs `while (l1 != null || l2 != null || carry != 0)` — catches trailing digits **and** a final overflow carry.
- Zero-pad the shorter list: `l1 != null ? l1.val : 0`.

---

## 🐌 Brute Force

Collapse each least-significant-first list into a `BigInteger` using increasing
place-values (`1, 10, 100, …`), add the two numbers with plain arithmetic, then peel
off the sum's digits (`sum % 10`) to rebuild a fresh least-significant-first list.
Correct and readable, but it materializes the whole number instead of streaming
digit-by-digit — it betrays the in-place spirit of the problem.

- **Time:** `O(n)` (one pass to read, one pass to rebuild)
- **Space:** `O(n)` (the `BigInteger` value + the new result list)

```java
public ListNode addTwoNumbersBrute(ListNode l1, ListNode l2) {
    BigInteger a = listToBigInteger(l1);
    BigInteger b = listToBigInteger(l2);
    BigInteger total = a.add(b);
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
```

---

## ⚡ Optimal

Stream both lists in lockstep. Maintain a single `carry`, add `digit + digit + carry`,
append `sum % 10` as a new node and forward `sum / 10`. The dummy node makes the head
return trivial; the unified loop condition handles unequal lengths and the final carry.

- **Time:** `O(n)` (single pass over the longer list)
- **Space:** `O(1)` auxiliary (the output list aside) — just one `carry` int

```java
public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    int carry = 0; // The "Accountant" tracking overflow

    while (l1 != null || l2 != null || carry != 0) {
        int x = (l1 != null) ? l1.val : 0;   // zero-pad shorter list
        int y = (l2 != null) ? l2.val : 0;

        int sum = carry + x + y;
        carry = sum / 10;                    // carry to next column
        curr.next = new ListNode(sum % 10);  // keep the ones digit
        curr = curr.next;

        if (l1 != null) l1 = l1.next;
        if (l2 != null) l2 = l2.next;
    }
    return dummy.next;
}
```

---

## 🎤 How to Explain to the Interviewer

"The problem gives me two linked lists where digits are stored least-significant digit first, so index 0 is the ones place, index 1 is the tens place, and so on — which actually makes elementary addition straightforward.

My brute-force baseline would be to walk each list, reconstruct the full integer using place values, add them as BigIntegers, then re-explode the digits back into a list. That works but wastes memory materializing the whole number.

The key insight is that I don't need the full number at all — I can simulate grade-school column addition directly on the nodes. I carry a single integer `carry` and at each step compute `sum = l1.val + l2.val + carry`, write `sum % 10` as the new node, and pass `sum / 10` forward.

I use a dummy head node so I never have to special-case the first node, and my loop condition is `while (l1 != null || l2 != null || carry != 0)` — the `carry != 0` clause is critical because `99 + 1 = 100` needs one extra iteration after both lists are exhausted. For unequal lengths I zero-pad: `l1 != null ? l1.val : 0`.

Time is O(max(m, n)) for the single pass; auxiliary space is O(1) — only one integer variable beyond the output list itself.

Edge cases: both lists are `[0]` (returns `[0]`), lists of different lengths, and a final carry that extends the result by one digit."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Linked List simulation of elementary arithmetic with a carry variable.

**Mnemonic — "Carry Over Accountant (Dummy Node + Unified Loop)"**
- **Dummy** anchors the head — no null-check gymnastics.
- **Accountant** (`carry`) ferries overflow into the next column.
- **Unified loop** `while (l1 || l2 || carry)` — never drop a digit or a final carry.

---

## ⚠️ Pitfalls

- **Forgetting the trailing carry.** `99 + 1 = 100` — the loop must fire one more time after both lists are null, which only happens if `carry != 0` is part of the condition.
- **Using `int` or `long` to reconstruct the number.** Long lists overflow numeric types; that is the entire reason LeetCode stores digits in a list. The carry-based approach sidesteps numeric overflow entirely.
- **Not zero-padding the shorter list.** When lists have different lengths, treat exhausted nodes as `0`, not as an early termination.
- **Returning `dummy` instead of `dummy.next`.** The dummy is a sentinel; the real head is one step ahead.

---

## 🗒️ Notes

- **Lists are reverse-ordered for free.** Because the least-significant digit is first, you can add left-to-right with no reversal — the brute force only needs `BigInteger` because it (needlessly) reconstructs the full number.
- **`int` overflows, `BigInteger` doesn't.** Naively reading both lists into a `long` breaks on long lists. The optimal carry method sidesteps numeric overflow entirely.
- **Recursive variant** (bonus): same O(n)/O(1) idea expressed as `add(l1, l2, carry)` with base case `l1 == null && l2 == null && carry == 0`.
