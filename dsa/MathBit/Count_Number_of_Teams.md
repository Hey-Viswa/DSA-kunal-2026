# Count Number of Teams

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MathBit` · **ID:** Q092
> **Companies:** GoldmanSachs
> **LeetCode:** [count-number-of-teams](https://leetcode.com/problems/count-number-of-teams/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an array `rating` of soldiers' ratings (all distinct), count the number of valid 3-soldier teams `(i, j, k)` where `i < j < k` and either `rating[i] < rating[j] < rating[k]` (increasing) or `rating[i] > rating[j] > rating[k]` (decreasing).

## 🧠 Intuition & Visualization

Fix the middle element `j`. For each `j`, count:
- `leftSmall`: elements to the left of j with rating < rating[j]
- `leftLarge`: elements to the left of j with rating > rating[j]
- `rightSmall`: elements to the right of j with rating < rating[j]
- `rightLarge`: elements to the right of j with rating > rating[j]

Valid increasing teams through j = `leftSmall * rightLarge`
Valid decreasing teams through j = `leftLarge * rightSmall`

Example: `rating = [2,5,3,4,1]`

For j=2 (rating[j]=3):
- leftSmall=1 (only 2), leftLarge=1 (only 5), rightSmall=1 (only 1), rightLarge=1 (only 4)
- Increasing: 1*1=1, Decreasing: 1*1=1 → contributes 2 teams.

| j | rating[j] | leftSmall | leftLarge | rightSmall | rightLarge | inc | dec |
|---|-----------|-----------|-----------|------------|------------|-----|-----|
| 0 | 2 | 0 | 0 | 2 | 2 | 0 | 0 |
| 1 | 5 | 1 | 0 | 1 | 2 | 0+2=2 | 0 |
| 2 | 3 | 1 | 1 | 1 | 1 | 1 | 1 |
| 3 | 4 | 2 | 1 | 1 | 0 | 0 | 1 |
| 4 | 1 | 0 | 4 | 0 | 0 | 0 | 0 |

Total = 3 teams (increasing: 2+1=3; decreasing: 0+1+1=2) — wait, total = 3.

## 🐌 Brute Force

- Triple nested loop: check all (i,j,k) triples.
- **Time:** O(n³) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Fix middle element, count left/right splits.

1. For each `j` from 1 to n-2:
   - Scan left (0 to j-1): count `leftSmall` and `leftLarge`.
   - Scan right (j+1 to n-1): count `rightSmall` and `rightLarge`.
   - Add `leftSmall * rightLarge + leftLarge * rightSmall` to answer.
2. Return answer.

**Time:** O(n²) · **Space:** O(1)

(O(n log n) with BIT/Fenwick tree but O(n²) is acceptable for n ≤ 1000.)

## 🎤 How to Explain to the Interviewer

"I fix the middle soldier j and count how many valid triples pass through j. For each j, I count elements smaller and larger than rating[j] on both sides. Increasing triples through j = leftSmall * rightLarge; decreasing = leftLarge * rightSmall. This is O(n²) since for each j I scan left and right in O(n). For n ≤ 1000 this is fine. An O(n log n) BIT solution exists but isn't needed here."

## 🔑 Pattern & Mnemonic

**Fix the middle element**: "Count left-smaller/left-larger and right-smaller/right-larger; multiply cross pairs."

## ⚠️ Pitfalls

- Ratings are all distinct (guaranteed), so no equality cases.
- Don't confuse the four counts: leftSmall * rightLarge (increasing), leftLarge * rightSmall (decreasing).
- j starts at index 1 (needs at least one element on each side).
- Sum can be large — use long if needed (n ≤ 1000, max ~10^8, fits in int).

## ✍️ Your turn

1. Init `count = 0`.
2. For each j from 1 to n-2: scan left for leftSmall/leftLarge; scan right for rightSmall/rightLarge.
3. `count += leftSmall * rightLarge + leftLarge * rightSmall`.
4. Return `count`.
5. Dry-run `[2,5,3,4,1]` in your notebook — verify answer = 3.
