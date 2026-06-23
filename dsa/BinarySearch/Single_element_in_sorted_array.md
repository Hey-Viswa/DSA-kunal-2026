# Single element in sorted array
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `BinarySearch` · **ID:** AP028
> **Companies:** Unspecified
> **LeetCode:** [single-element-in-a-sorted-array](https://leetcode.com/problems/single-element-in-a-sorted-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a sorted array where every element appears exactly twice except one element which appears once, find the single element. Run in O(log n) time and O(1) space.

## 🧠 Intuition & Visualization
**Binary Search on index parity**: Before the single element, pairs follow pattern: arr[even] == arr[odd] (pair starts at even index). After the single element, this pattern is disrupted: arr[even] != arr[odd]. We binary search for where the disruption begins.

Array: [1, 1, 2, 3, 3, 4, 4, 8, 8]

| Step | low | high | mid | parity | arr[mid]==arr[mid+1]? | action |
|------|-----|------|-----|--------|----------------------|--------|
| 1 | 0 | 8 | 4 | even | arr[4]=3==arr[5]=4? No | left half disturbed: high=4 |

Wait — let me redo. Mid=4, arr[4]=3. Since mid is even, check arr[mid]==arr[mid+1]: arr[4]=3, arr[5]=4. Not equal → the single element is at mid or to the left → high=4.

| Step | low | high | mid | mid even? | arr[mid]==arr[mid±1]? | action |
|------|-----|------|-----|-----------|----------------------|--------|
| 1 | 0 | 8 | 4 | yes | arr[4]=3 ≠ arr[5]=4 | high=4 |
| 2 | 0 | 4 | 2 | yes | arr[2]=2 ≠ arr[3]=3 | high=2 |
| 3 | 0 | 2 | 1 | no (odd) | arr[1]=1 == arr[0]=1 | pattern intact on left → low=2 |
| 4 | 2 | 2 | — | low==high | return arr[2]=2 ✓ |

## 🐌 Brute Force
XOR all elements — duplicates cancel out, leaving the single element.
- **Time:** O(n) · **Space:** O(1) — elegant but not O(log n)

Linear scan: check consecutive pairs.
- **Time:** O(n) · **Space:** O(1)

## ⚡ Optimal
**Binary Search on parity**:
- Ensure mid is even: if mid is odd, decrement it.
- If `arr[mid] == arr[mid+1]`: pair is intact here, single element is to the right → `low = mid + 2`.
- Else: pair broken, single element is at mid or to the left → `high = mid`.
- **Time:** O(log n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"Every element appears twice except one. XOR gives O(n). For O(log n), I use binary search with a parity insight: before the single element, pairs start at even indices — arr[even]==arr[even+1]. After the single element, this pattern breaks. I always move mid to an even index. If arr[mid]==arr[mid+1], the pair is intact and the single element is to the right. If not, it's at mid or to the left. Binary search converges in O(log n), space O(1)."

## 🔑 Pattern & Mnemonic
**Parity-based binary search** — even-odd pair alignment breaks at the single element.
Mnemonic: **EVEN-PAIR** — Even index should pair with the next; if it doesn't, you've found the boundary.

## ⚠️ Pitfalls
- Always normalize mid to even before checking: `if mid % 2 == 1: mid--`.
- The `high = n-1` must point to an even index too (arrays of odd length, the last element is at an even index since 0-indexed length 9 → last index 8 = even).
- When `arr[mid] == arr[mid+1]`: `low = mid + 2` (skip both of the valid pair).
- Edge cases: single element at the very beginning or very end.

## ✍️ Your turn
1. Initialize `low = 0`, `high = n-1`.
2. While `low < high`: `mid = (low + high) / 2`. If `mid % 2 == 1: mid--`.
3. If `arr[mid] == arr[mid+1]`: `low = mid + 2`. Else: `high = mid`.
4. Return `arr[low]`.
5. Dry-run [3, 3, 7, 7, 10, 11, 11] in your notebook, tracking low, high, mid at each step. Confirm answer is 10.
