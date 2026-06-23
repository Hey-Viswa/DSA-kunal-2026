# Product of array except itself
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP018
> **Companies:** Amazon, Deshaw, Flipkart, Intuit, Morganstanley
> **LeetCode:** [product-of-array-except-self](https://leetcode.com/problems/product-of-array-except-self/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array, return an array `answer` where `answer[i]` is the product of all elements except `nums[i]`. You must not use division and run in O(n) time.

## 🧠 Intuition & Visualization
**Prefix and suffix products**: For each index i, the answer is `(product of all elements to the left) × (product of all elements to the right)`. Compute prefix products left-to-right, then suffix products right-to-left, and multiply them.

Array: [1, 2, 3, 4]

| Index | Prefix (left product) | Suffix (right product) | Answer |
|-------|----------------------|------------------------|--------|
| 0 | 1 | 2×3×4=24 | 24 |
| 1 | 1 | 3×4=12 | 12 |
| 2 | 1×2=2 | 4 | 8 |
| 3 | 1×2×3=6 | 1 | 6 |

Answer: [24, 12, 8, 6]

## 🐌 Brute Force
For each i, multiply all elements except nums[i].
- **Time:** O(n²) · **Space:** O(1) excluding output

Or: compute total product and divide by nums[i] — but division is forbidden, and fails on zeros.

## ⚡ Optimal
**Left-pass + Right-pass in place**:
1. First pass (left to right): fill `answer[i]` with product of all elements to the left.
2. Second pass (right to left): multiply `answer[i]` by running right product.
- **Time:** O(n) · **Space:** O(1) excluding output array

## 🎤 How to Explain to the Interviewer
"We need the product of all elements except self without division. The insight: answer[i] = prefix_product[i] × suffix_product[i]. I do two passes: first I fill the answer array with prefix products, using answer[0]=1 and building left to right. Then I do a right-to-left pass with a running suffix multiplier, multiplying into each answer[i]. This gives O(n) time and O(1) extra space since the output array doesn't count. Edge cases: zeros in the array are handled naturally since products propagate zeros correctly."

## 🔑 Pattern & Mnemonic
**Prefix × Suffix product** — the classic no-division trick.
Mnemonic: **PS** — Prefix pass then Suffix pass, multiply in-place.

## ⚠️ Pitfalls
- Initialize prefix as 1 for index 0 (no elements to its left).
- Don't skip the output array initialization to 1 before the suffix pass.
- Two zeros in array: both answers for each would be 0, and the non-zero positions also become 0 — handled correctly by this algorithm.
- One zero: only the zero's position gets a non-zero product (product of all others).

## ✍️ Your turn
1. Create `answer[n]`. Set `answer[0] = 1`.
2. Left pass: `for i=1 to n-1: answer[i] = answer[i-1] * nums[i-1]`.
3. Initialize `suffix = 1`.
4. Right pass: `for i=n-1 to 0: answer[i] *= suffix; suffix *= nums[i]`.
5. Dry-run [2, 3, 0, 4] in your notebook tracing both passes and the suffix multiplier.
