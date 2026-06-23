# Sum of Subarray Ranges
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q006
> **Companies:** Amazon, Google, Meta, Microsoft
> **LeetCode:** [sum-of-subarray-ranges](https://leetcode.com/problems/sum-of-subarray-ranges/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, find the sum of all subarray ranges. The range of a subarray is `max(subarray) - min(subarray)`. Return the sum of ranges over all subarrays. (LeetCode 2104.)

## 🧠 Intuition & Visualization
**O(n²) brute force is acceptable** for n ≤ 1000. The O(n) optimal uses monotonic stacks to compute "sum of subarray maximums" and "sum of subarray minimums" separately, then subtract.

**Dry run: nums = [1,2,3]:**

| Subarray | Min | Max | Range |
|----------|-----|-----|-------|
| [1] | 1 | 1 | 0 |
| [2] | 2 | 2 | 0 |
| [3] | 3 | 3 | 0 |
| [1,2] | 1 | 2 | 1 |
| [2,3] | 2 | 3 | 1 |
| [1,2,3] | 1 | 3 | 2 |

**Sum = 4.**

## 🐌 Brute Force
Two nested loops: outer for start, inner for end; track running min and max; add max-min to answer.

**Time: O(n²) / Space: O(1)**

## ⚡ Optimal
**Monotonic Stack — O(n).**

Sum of ranges = Sum of subarray maximums − Sum of subarray minimums.

For each element `nums[i]`, compute how many subarrays have `nums[i]` as their maximum (and minimum):
- `left[i]` = distance to previous greater (or equal) element.
- `right[i]` = distance to next strictly greater element.
- Contribution to sum of maxes = `nums[i] * left[i] * right[i]`.
- Do similarly for sum of mins (using previous smaller and next smaller or equal).

**Time: O(n) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"The brute force is O(n²): for every start index, extend and track min and max, adding range each time. This is fine for n ≤ 1000. For the optimal O(n) solution, I decompose: sum of ranges = sum of subarray maxes minus sum of subarray mins. Each can be computed in O(n) using a monotonic stack, where for each element I find how many subarrays it is the max or min of. The contribution is element value times (distance to previous dominant) times (distance to next dominant). Careful with strict vs. non-strict comparisons to avoid double-counting. Time O(n), space O(n)."

## 🔑 Pattern & Mnemonic
**Range sum = Max sum − Min sum → use monotonic stacks.** Mnemonic: "Decompose range into two separate problems you already know."

## ⚠️ Pitfalls
- For sum-of-maxes: use "previous greater or equal" (left boundary) and "next strictly greater" (right boundary) to avoid double counting elements equal in value.
- For sum-of-mins: use "previous smaller or equal" and "next strictly smaller".
- The brute force O(n²) may TLE for large n — always clarify constraints.
- Starting with the wrong sign: it's max_sum − min_sum, not the other way.

## ✍️ Your turn
1. Brute force first: nested loops, track curMin and curMax, accumulate.
2. For optimal: implement `sumSubarrayMaxs` and `sumSubarrayMins` using monotonic stack.
3. Return `sumMaxs - sumMins`.
4. Dry-run nums=[4,3,2,1] in your notebook: all subarrays in O(n²), then verify with O(n).
5. Check your boundary conditions for equal elements carefully.
