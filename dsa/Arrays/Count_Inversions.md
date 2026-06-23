# Count Inversions
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP021
> **Companies:** Adobe, Amazon, Bankbazaar, Flipkart, Google, Microsoft, Myntra, Salesforce
> **LeetCode:** [count-inversions](https://leetcode.com/problems/count-the-number-of-inversions/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array, count the number of inversions: pairs (i, j) where i < j but arr[i] > arr[j]. This measures how far the array is from being sorted.

## 🧠 Intuition & Visualization
**Modified Merge Sort**: During the merge step, when we pick an element from the right half before finishing the left half, all remaining elements in the left half form inversions with that element. Count them without extra iteration.

Array: [5, 3, 2, 4, 1]

Merge sort divides and at each merge step counts:

| Merge | Left half | Right half | Inversions counted |
|-------|-----------|------------|--------------------|
| [5],[3] | [5] | [3] | 3<5 → 1 inversion |
| [2],[4] | [2] | [4] | 0 |
| [3,5],[2,4] | [3,5] | [2,4] | 2 then 2→4 pass |
| ...etc. | | | total=8 |

Total inversions in [5,3,2,4,1] = 7 (pairs: (5,3),(5,2),(5,4),(5,1),(3,2),(3,1),(2,1) = 7 wait: (5,3),(5,2),(5,4),(5,1),(3,2),(3,1),(4,1) = 7).

During merge of sorted halves: when `right[j] < left[i]`, all elements left[i..mid] (which are all >= left[i]) are inversions with right[j]. Add `mid - i + 1` to count.

## 🐌 Brute Force
For each pair (i, j) with i < j, check if arr[i] > arr[j]. Count matches.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Modified Merge Sort** — count inversions during merge step.
- **Time:** O(n log n) · **Space:** O(n) for temp array

## 🎤 How to Explain to the Interviewer
"An inversion is a pair where a larger element appears before a smaller one. Brute force is O(n²). The optimal modifies merge sort: during the merge step, when we pick an element from the right subarray, it means it's smaller than all remaining elements in the left subarray — each of those is an inversion. So we add the count of remaining left elements to our inversion count. This happens naturally during the merge, giving O(n log n) overall with O(n) extra space."

## 🔑 Pattern & Mnemonic
**Merge sort = divide + count cross-half inversions** — inversions only happen when right element beats left.
Mnemonic: **MIC** — Merge sort, Inversions counted when right < left remaining.

## ⚠️ Pitfalls
- Only count inversions when picking from the RIGHT half during merge (not left).
- The count to add is `mid - left_pointer + 1` (all remaining left elements, as they're all > right element since left is sorted).
- Use `long` for the inversion count — can be up to n*(n-1)/2 ≈ 10^10 for large n.
- The merge sort still needs to actually sort the array for the algorithm to work correctly across recursive calls.

## ✍️ Your turn
1. Write a standard merge sort skeleton with a `count` variable passed by reference (or returned).
2. In the merge step: when `right[j] < left[i]`, add `mid - i + 1` to count, then place right[j] in output.
3. When left[i] <= right[j], place left[i] normally (no inversion to add).
4. Return `count` accumulated from all recursive calls.
5. Dry-run [3, 1, 2] in your notebook: split, merge [3]&[1] (count=1), merge [1,3]&[2] (count=?).
