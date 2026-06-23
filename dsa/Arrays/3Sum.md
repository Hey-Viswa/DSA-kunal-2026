# 3Sum
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** AP010
> **Companies:** Adobe, Amazon, Microsoft, Morganstanley, Samsung
> **LeetCode:** [3sum](https://leetcode.com/problems/3sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array, find all unique triplets [a, b, c] such that a + b + c = 0. The solution set must not contain duplicate triplets.

## 🧠 Intuition & Visualization
**Sort + Two Pointers**: Sort the array. Fix one element arr[i], then use two pointers l=i+1, r=n-1 to find pairs summing to -arr[i]. Sorting enables two-pointer and also makes duplicate skipping easy.

Sorted array: [-4, -1, -1, 0, 1, 2]

| i | arr[i] | l | r | sum | action |
|---|--------|---|---|-----|--------|
| 0 | -4 | 1 | 5 | -4+(-1)+2=-3 | sum<0: l++ |
| 0 | -4 | 2 | 5 | -4+(-1)+2=-3 | sum<0: l++ |
| 0 | -4 | 3 | 5 | -4+0+2=-2 | sum<0: l++ |
| 0 | -4 | 4 | 5 | -4+1+2=-1 | sum<0: l++ |
| 0 | -4 | 5 | 5 | l==r stop | move i |
| 1 | -1 | 2 | 5 | -1+(-1)+2=0 | found! skip dups, l++, r-- |
| 1 | -1 | 3 | 4 | -1+0+1=0 | found! l++, r-- |
| ... | | | | | |

Result: [[-1,-1,2], [-1,0,1]]

## 🐌 Brute Force
Three nested loops, try all triplets (i, j, k). Use a set to avoid duplicates.
- **Time:** O(n³) · **Space:** O(n) for the result set

## ⚡ Optimal
**Sort + Two Pointers**:
- Sort the array.
- Fix i from 0 to n-3; skip duplicate arr[i].
- Use l=i+1, r=n-1 to find pairs summing to -arr[i].
- If sum == 0: record, skip all duplicate l and r values.
- If sum < 0: l++; if sum > 0: r--.
- **Time:** O(n²) · **Space:** O(1) excluding output

## 🎤 How to Explain to the Interviewer
"We need all unique triplets summing to zero. Brute force is O(n³). I sort first, then fix one element and use two pointers for the rest — O(n²) total. Sorting helps because equal elements are adjacent, making duplicate skipping straightforward. When I find a valid triplet, I advance both pointers and skip any duplicates. Key edge cases: when arr[i] > 0 after sorting, we can break early since no two positive numbers sum to a negative. Also skip arr[i] == arr[i-1] to avoid duplicate triplets at the outer loop."

## 🔑 Pattern & Mnemonic
**Sort + Fix + Two Pointers** — the standard multi-sum template.
Mnemonic: **SFT** — Sort, Fix one, Two-pointer the rest.

## ⚠️ Pitfalls
- Skip duplicates at the outer loop: `if i > 0 && arr[i] == arr[i-1]: continue`.
- Skip duplicates at inner pointers after finding a triplet: while arr[l] == arr[l+1]: l++.
- Early termination: if arr[i] > 0, break (sorted array, sum can't be 0).
- Don't start inner pointers at 0 and n-1 — they start at i+1 and n-1.

## ✍️ Your turn
1. Sort the array.
2. Loop i from 0 to n-3; skip if `i > 0 && arr[i] == arr[i-1]`.
3. Set `l = i+1`, `r = n-1`. While `l < r`: compute sum, handle three cases.
4. On finding sum==0: add to result, skip duplicate l's and r's, then move both pointers.
5. Dry-run [-2, 0, 0, 2, 2] in your notebook tracking all found triplets and skipped duplicates.
