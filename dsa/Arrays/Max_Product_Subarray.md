# Max Product Subarray
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP169
> **Companies:** Amazon, Google
> **LeetCode:** [maximum-product-subarray](https://leetcode.com/problems/maximum-product-subarray/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, find the contiguous subarray that has the largest product, and return that product.

## 🧠 Intuition & Visualization
Negative numbers complicate things: multiplying two negatives gives a positive. So the current minimum product could flip to the maximum when multiplied by the next negative. Track BOTH `maxProd` and `minProd` at each position.

At each step:
- `currMax = max(nums[i], maxProd * nums[i], minProd * nums[i])`
- `currMin = min(nums[i], maxProd * nums[i], minProd * nums[i])`
- Update global `result = max(result, currMax)`

**Example:** `nums = [2, 3, -2, 4]`

| i | nums[i] | maxProd | minProd | result |
|---|---------|---------|---------|--------|
| 0 | 2 | 2 | 2 | 2 |
| 1 | 3 | 6 | 3 | 6 |
| 2 | -2 | -2 | -12 | 6 |
| 3 | 4 | -8 | -48 | 6 |

Answer: 6 ([2,3])

**Example with negatives:** `nums = [-2, 3, -4]`

| i | nums[i] | maxProd | minProd | result |
|---|---------|---------|---------|--------|
| 0 | -2 | -2 | -2 | -2 |
| 1 | 3 | 3 | -6 | 3 |
| 2 | -4 | 24 | -12 | 24 |

Answer: 24 ([-2,3,-4])

## 🐌 Brute Force
Check all subarrays, compute product, track maximum.
- **Time:** O(n²)
- **Space:** O(1)

## ⚡ Optimal
**Track max and min simultaneously:**
1. `maxProd = minProd = result = nums[0]`.
2. For `i` from 1 to n-1:
   - Compute candidates: `nums[i]`, `maxProd * nums[i]`, `minProd * nums[i]`.
   - `newMax = max of all three`, `newMin = min of all three`.
   - Update `maxProd = newMax`, `minProd = newMin`.
   - `result = max(result, maxProd)`.
3. Return `result`.

- **Time:** O(n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"This is tricky because of zeros and negatives. A negative times a negative can give the maximum product. So at each position, I track both the maximum and minimum product ending here — because the current minimum (most negative) could become the maximum when multiplied by a future negative. At each step, I compute three candidates: the number itself (restart), maxProd times the number, and minProd times the number — then take max and min of all three. Time O(n), space O(1). Edge cases: array with a single element, all negatives, or zeros which reset the chain."

## 🔑 Pattern & Mnemonic
**Track both max and min — negatives can flip them.**
Mnemonic: "Min today, max tomorrow (when multiplied by negative)."

## ⚠️ Pitfalls
- Must update both max and min simultaneously — don't use the already-updated maxProd to compute minProd in the same iteration.
- Zero resets the product — `nums[i]` alone as a candidate handles this (restart from current element).
- Single element array: return `nums[0]`.
- The answer might be a single element (if all products are negative except one element).

## ✍️ Your turn
1. Init `maxP = minP = res = nums[0]`.
2. Loop `i` from 1 to n-1: compute temp candidates, update maxP/minP, update res.
3. Use a temp variable to save old maxP before overwriting.
4. Return `res`.
5. Dry-run `[-2,3,-4]` in your notebook tracking all three values per step.
