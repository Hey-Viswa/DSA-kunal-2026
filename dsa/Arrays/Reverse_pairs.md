# Reverse pairs
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Arrays` · **ID:** AP024
> **Companies:** Unspecified
> **LeetCode:** [reverse-pairs](https://leetcode.com/problems/reverse-pairs/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array, count the number of **reverse pairs**: pairs (i, j) where i < j and `nums[i] > 2 * nums[j]`. This is stricter than a regular inversion.

## 🧠 Intuition & Visualization
**Modified Merge Sort**: Like Count Inversions but with condition `left[i] > 2 * right[j]`. Key: count the pairs BEFORE merging (while both halves are still sorted), then merge normally.

Example: [7, 5, 6, 4]

Merge sort splits: [7,5] and [6,4] → sorted to [5,7] and [4,6].

Count pairs between [5,7] and [4,6]:
- Is 5 > 2*4=8? No. So 7 > 2*4=8? No (7 <= 8). Move left pointer.
  Wait: 7 > 2*4? 7 > 8? No. So count = 0 for right[j]=4.
- Is 5 > 2*6=12? No. 7 > 12? No. Count = 0 for right[j]=6.

Then within [7,5] → split [7],[5]:
- Is 7 > 2*5=10? No. Count = 0.

And [6,4] → split [6],[4]:
- Is 6 > 2*4=8? No. Count = 0.

For [1,3,2,3,1]: pairs where nums[i] > 2*nums[j], i<j → [3,1]: 3>2, yes. 2 pairs.

| Step | Left sorted | Right sorted | Count logic |
|------|-------------|--------------|-------------|
| count phase | [2,3] | [1,3] | 3>2*1=2 yes (1 left elem ≥ 3), 2>2*1 yes (1 elem), 2>2*3? no |
| merge phase | merge normally | | |

Count pairs using two pointers across halves (since halves are sorted, once left[i] <= 2*right[j], all subsequent left elements also won't satisfy for this right[j]).

## 🐌 Brute Force
Try all pairs (i, j) with i < j. Check if nums[i] > 2 * nums[j].
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Modified Merge Sort** — count cross-pairs BEFORE merging, then merge normally.
- **Time:** O(n log n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"We need pairs where nums[i] > 2*nums[j] with i < j. Brute force is O(n²). The optimal extends merge sort: when both halves are sorted, I use two pointers to count valid pairs across the halves in O(n) per level. For each left[i], I advance a right pointer j until left[i] <= 2*right[j]; all positions before j are valid. Then I do the regular merge. The two-pointer count works because both halves are sorted — as left[i] increases, j can only move forward. Total O(n log n). Important: count BEFORE merging, not during."

## 🔑 Pattern & Mnemonic
**Merge sort with pre-merge count** — sorted halves enable two-pointer counting.
Mnemonic: **CPM** — Count first, then merge (Pairs before Merge).

## ⚠️ Pitfalls
- Count pairs BEFORE merging (not during) — counting during merge corrupts the sorted order needed for counting.
- The right pointer for counting is separate from the merge pointer.
- Use `long` to avoid overflow: `2 * nums[j]` can overflow int if nums[j] is large.
- The condition is `nums[i] > 2 * nums[j]`, not `>=` — be precise.

## ✍️ Your turn
1. Write merge sort. In the `merge(left, right)` function, before the merge step, add the count step.
2. Count step: use pointer `j=0` in right. For each `i` in left: while `j < right.length && left[i] > 2L * right[j]`: `j++`. Add `j` to count (all right elements before j form a valid pair with left[i]).
3. Then do the regular merge.
4. Accumulate count from all recursive calls.
5. Dry-run [3, 1, 2] in your notebook: count between [3] and [1]: 3>2*1=2 yes, count=1. Then merge [1,2,3]. Verify.
