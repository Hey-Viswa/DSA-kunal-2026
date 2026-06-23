# Product of Array Except Self
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q104
> **Companies:** GoldmanSachs
> **LeetCode:** [product-of-array-except-self](https://leetcode.com/problems/product-of-array-except-self/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, return an array `answer` such that `answer[i]` equals the product of all elements of `nums` except `nums[i]`. Solve in O(n) time without using the division operator.

## 🧠 Intuition & Visualization
`answer[i] = (product of all elements to the left of i) × (product of all elements to the right of i)`.

Two passes: left prefix products, then right suffix products multiplied in.

nums = [1, 2, 3, 4]:

| idx  | 0 | 1 | 2  | 3  |
|------|---|---|----|----|
| left | 1 | 1 | 2  | 6  |
| right| 24| 12| 4  | 1  |
| ans  | 24| 12| 8  | 6  |

Left[i] = product of nums[0..i-1]; Right[i] = product of nums[i+1..n-1]. answer[i] = left[i] * right[i].

## 🐌 Brute Force
For each i, multiply all other elements. **Time: O(n²)** / **Space: O(1)** extra. Disqualified by the constraint "no division."

## ⚡ Optimal
**Prefix + suffix product (two-pass, O(1) extra space):**
1. Build `ans[i]` = left product up to i (left pass).
2. Maintain a running `right` product (starting 1), multiply into `ans[i]` right-to-left.

**Time: O(n)** / **Space: O(1)** extra (output array doesn't count).

## 🎤 How to Explain to the Interviewer
"I can't use division, so I need to compute left product and right product separately for each index. First pass left-to-right: ans[i] holds the product of everything to the left. Second pass right-to-left: I maintain a running right product and multiply it into ans[i]. This gives the product of all elements except self. O(n) time and O(1) extra space — the output array itself doesn't count. Edge cases: zeros in the array — if one zero, only the position of zero gets a nonzero answer; if two or more zeros, all answers are zero. This approach handles zeros naturally without special casing."

## 🔑 Pattern & Mnemonic
**"Left prefix × right suffix"**. Mnemonic: *everything to my left times everything to my right — build each half in one pass.*

## ⚠️ Pitfalls
- Don't forget to initialize left product accumulator to 1 (not 0).
- The output array is allowed — it's the "extra" space that must be O(1).
- Zeros: the approach handles them naturally; no special case needed.
- Negative numbers: no issue — pure multiplication works.

## ✍️ Your turn
1. Initialize ans[0] = 1; for i 1..n-1: ans[i] = ans[i-1] * nums[i-1].
2. right = 1; for i n-1..0: ans[i] *= right; right *= nums[i].
3. Return ans.
5. Dry-run [1,2,3,4] in your notebook — trace both passes step by step.
