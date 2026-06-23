# Minimize Maximum Pair Sum in Array
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q130
> **Companies:** Adobe
> **LeetCode:** [minimize-maximum-pair-sum-in-array](https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums` of even length `n`, pair the elements into `n/2` pairs. The pair sum is the sum of elements in a pair. Return the minimum possible maximum pair sum over all valid pairings.

## 🧠 Intuition & Visualization
To minimize the maximum pair sum, pair the largest element with the smallest. This greedily keeps the biggest values from "stacking" together.

**Analogy:** Pair the tallest person with the shortest so no pair is "doubly tall."

**Example:** `nums = [3, 5, 2, 3]`

Sorted: `[2, 3, 3, 5]`

| Pair | Elements | Sum |
|------|----------|-----|
| Pair 1 | 2 + 5 | 7 |
| Pair 2 | 3 + 3 | 6 |

Maximum = 7. This is optimal (any other pairing gives max ≥ 7).

## 🐌 Brute Force
Try all ways to partition `n` elements into `n/2` pairs. `(n-1)!! = (n-1)×(n-3)×...×1` pairings — too many.

- **Time:** O(n!! × n) ≈ exponential
- **Space:** O(n)

## ⚡ Optimal
**Sort + two pointers:**
1. Sort `nums`.
2. `lo = 0`, `hi = n - 1`, `maxPairSum = 0`.
3. While `lo < hi`: `maxPairSum = max(maxPairSum, nums[lo] + nums[hi])`; lo++; hi--.
4. Return `maxPairSum`.

- **Time:** O(n log n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The greedy insight is: to minimize the maximum pair sum, always pair the current minimum with the current maximum. After sorting, I use two pointers — one at each end — and pair them together. The maximum of all such pairs is the answer. This works because if we deviate from this pairing, we'd be forced to create a pair with two large elements, which would only increase the maximum. Sort is O(n log n), the two-pointer scan is O(n)."

## 🔑 Pattern & Mnemonic
**Sort + pair min with max** — classic greedy balancing.
Mnemonic: *"Smallest meets largest — no one suffers alone."*

## ⚠️ Pitfalls
- Sort ascending before applying the two-pointer approach.
- Track the maximum across all pairs (not just the last pair).
- `n` is guaranteed even, so `lo < hi` will end exactly at the midpoint.
- All elements are positive in this problem but the approach works for any integers too.

## ✍️ Your turn
1. Sort nums ascending.
2. Initialize lo=0, hi=n-1, ans=0.
3. While lo < hi: ans = max(ans, nums[lo]+nums[hi]); lo++; hi--.
4. Return ans.
5. Dry-run `[3,5,2,3]` in your notebook after sorting.
