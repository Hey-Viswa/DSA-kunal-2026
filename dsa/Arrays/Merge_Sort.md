# Merge Sort

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP051
> **Companies:** Amazon, Google, Meta, Microsoft
> **LeetCode:** [merge-sort](https://leetcode.com/problems/merge-sort/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Implement Merge Sort: sort an array of integers using the divide-and-conquer paradigm. Divide the array into two halves, recursively sort each, then merge the two sorted halves.

## 🧠 Intuition & Visualization

**Key insight:** Split until single elements (trivially sorted), then merge pairs in order. The merge step is the core: use two pointers on the two sorted halves, always picking the smaller.

**Example:** [38, 27, 43, 3, 9, 82, 10]

```
               [38,27,43,3,9,82,10]
              /                    \
       [38,27,43,3]            [9,82,10]
       /          \             /      \
   [38,27]      [43,3]      [9,82]    [10]
   /     \      /    \      /    \
 [38]   [27]  [43]  [3]  [9]  [82]
   \     /      \   /      \   /
  [27,38]      [3,43]     [9,82]
       \          /          \
      [3,27,38,43]           [9,10,82]
                   \          /
             [3,9,10,27,38,43,82]
```

**Merge of [27,38] and [3,43]:**

| L ptr | R ptr | Compare | Output |
|-------|-------|---------|--------|
| 27    | 3     | 3 < 27  | 3      |
| 27    | 43    | 27 < 43 | 27     |
| 38    | 43    | 38 < 43 | 38     |
| —     | 43    | copy R  | 43     |

## 🐌 Brute Force

Compare every pair and sort by swapping — O(n²) bubble/insertion/selection sort.

## ⚡ Optimal

**Merge Sort (Divide and Conquer)**

- `mergeSort(arr, l, r)`: if l >= r, return. mid = (l+r)/2. Recurse left and right. Merge.
- `merge(arr, l, mid, r)`: use a temp array; two pointers i=l, j=mid+1; pick smaller into temp; copy remainder; copy temp back to arr.

**Time:** O(n log n) guaranteed (all cases) · **Space:** O(n) for temp array

## 🎤 How to Explain to the Interviewer

"Merge Sort is a classic divide-and-conquer algorithm. I split the array in half recursively until each piece has one element, which is trivially sorted. Then I merge pairs of sorted halves using a two-pointer technique — always pick the smaller front element. The merge step takes O(n), and there are O(log n) levels of recursion, giving O(n log n) total time in all cases — best, worst, and average. Space is O(n) for the temporary merge buffer, plus O(log n) for the call stack. Merge Sort is stable and preferred over quicksort when stability matters or the data is on disk (external sort)."

## 🔑 Pattern & Mnemonic

**Divide and Conquer — split then merge** — Mnemonic: **"Split until one, merge with two pointers."**

Merge Sort's merge step also underlies: Count Inversions, Merge K Sorted Lists.

## ⚠️ Pitfalls

- `mid = l + (r - l) / 2` to avoid integer overflow, not `(l + r) / 2`.
- After merge, copy temp back to the original array (common forget).
- The recursion must stop at `l >= r`, not just `l == r`.
- Merge Sort is stable — equal elements from the left half should come before those from the right.

## ✍️ Your turn

1. Write `mergeSort(int[] arr, int l, int r)` with base case l>=r.
2. Compute mid; recurse left [l..mid], recurse right [mid+1..r].
3. Write `merge(arr, l, mid, r)`: create temp array; merge with two pointers; copy back.
4. Test with [5, 2, 4, 6, 1, 3] — draw the full recursion tree in your notebook.
5. Verify the merge step on [2,5] and [1,4] separately before testing the full sort.
