# Merge 2 sorted array without xtra space
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP003
> **Companies:** Amdocs, Brocade, GoldmanSachs, Junipernetworks, Linkedin, Microsoft, Quikr, Synopsys, Zoho
> **LeetCode:** [merge-sorted-array](https://leetcode.com/problems/merge-sorted-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two sorted arrays arr1 (size m) and arr2 (size n), merge them in-place so that arr1 contains the first m elements in sorted order and arr2 contains the remaining n elements. No extra array allowed.

## 🧠 Intuition & Visualization
**Gap method (Shell sort idea)**: Use a gap = ceil((m+n)/2). Compare elements gap apart across the combined virtual array. If they are out of order, swap them. Halve the gap and repeat until gap = 1 is done.

| Round | Gap | Comparisons (virtual index) | Action |
|-------|-----|-----------------------------|--------|
| 1 | 4 | [0]vs[4], [1]vs[5], ... | swap if left > right |
| 2 | 2 | [0]vs[2], [1]vs[3], ... | swap if left > right |
| 3 | 1 | [0]vs[1], [1]vs[2], ... | swap if left > right |

arr1=[1,4,7], arr2=[2,3,6] → after all rounds → arr1=[1,2,3], arr2=[4,6,7].

Alternatively: **two-pointer from the back**: place largest element at end of arr1's extended space (LeetCode variant where arr1 has extra space).

## 🐌 Brute Force
Copy arr2 into arr1's extra space, then sort the entire array.
- **Time:** O((m+n) log(m+n)) · **Space:** O(1) if sorting in place, but requires arr1 to have m+n capacity.

## ⚡ Optimal
**Gap method** — iterate with decreasing gap values (ceil(gap/2) each round).
- **Time:** O((m+n) log(m+n)) · **Space:** O(1) — truly no extra space

**Two-pointer from end** (only for LeetCode variant where arr1 has n extra zeros at end):
- **Time:** O(m+n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need to merge two sorted arrays without extra space. For the LeetCode variant where arr1 has m+n capacity, I use three pointers from the back: p1 at index m-1, p2 at n-1, and fill from index m+n-1 downward — O(m+n) time. For the true no-extra-space version with separate arrays, I use the gap method inspired by Shell sort: start with gap = ceil((m+n)/2), compare and swap elements that are gap apart in the virtual concatenation, then halve the gap. This runs in O((m+n)log(m+n)) time and O(1) space. The edge cases are when gap becomes 1 and when comparing across array boundaries."

## 🔑 Pattern & Mnemonic
**Gap method** = Shell sort applied to a virtual merged array.
Mnemonic: **GAP** — Get gap (ceil), Apply swap, Pare gap (halve).

## ⚠️ Pitfalls
- Gap must be computed as `ceil(gap/2)` — integer division floors, so do `(gap + 1) / 2`.
- When comparing at virtual indices, you need to map to actual arr1/arr2 indices carefully (if idx < m → arr1, else arr2 with offset).
- Stop when gap becomes 0 (not 1; after gap=1 round, set gap to 0 to exit).
- Two-pointer-from-end approach only works when arr1 has extra capacity.

## ✍️ Your turn
1. Compute initial `gap = ceil((m+n)/2)`.
2. While gap > 0: iterate with pointers i=0, j=gap; if virtual[i] > virtual[j] swap; advance both; at end set `gap = (gap == 1) ? 0 : ceil(gap/2)`.
3. Map virtual index to real: `idx < m ? arr1[idx] : arr2[idx - m]`.
4. Handle the cross-boundary swap carefully.
5. Dry-run arr1=[1,3,5], arr2=[2,4,6] with gap=3 then 2 then 1 in your notebook.
