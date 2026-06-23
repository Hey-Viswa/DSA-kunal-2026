# Find K Closest Elements
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `BinarySearch` · **ID:** Q020
> **Companies:** Amazon
> **LeetCode:** [find-k-closest-elements](https://leetcode.com/problems/find-k-closest-elements/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a **sorted** integer array `arr`, an integer `k`, and an integer `x`, return the `k` closest integers to `x` in the array. The result should also be sorted in ascending order. Tie-breaking: if two elements are equidistant, prefer the smaller one.

## 🧠 Intuition & Visualization
The k closest elements form a **contiguous subarray** of length k (since arr is sorted). Binary search for the best **left boundary** of this window. The window is `arr[left..left+k-1]`.

**Key comparison:** To decide if window `[mid, mid+k-1]` or `[mid+1, mid+k]` is better, compare:
- `x - arr[mid]` vs `arr[mid+k] - x` (how far x is from left edge vs right edge of extended window)
- If `x - arr[mid] <= arr[mid+k] - x` → keep or shift left (left window is better or tie → prefer smaller)
- Else shift right

**Example:** `arr=[1,2,3,4,5], k=4, x=3`

| mid | arr[mid] | arr[mid+k] | x-arr[mid]=3-1=2 | arr[mid+k]-x=5-3=2 | Decision |
|-----|----------|-----------|------------------|--------------------|----------|
| 0   | 1        | 5         | 2                | 2                  | equal → left (≤), hi=mid=0 |

Left = 0, window = `[1,2,3,4]`.

## 🐌 Brute Force
Sort by distance from x, take first k, re-sort by value.
- **Time:** O(n log n)  
- **Space:** O(k)

Or use two pointers from both ends, shrinking until k remain: O(n-k) time, O(1) space.

## ⚡ Optimal
**Binary Search on the left boundary:**
1. `lo = 0, hi = arr.length - k` (left pointer can be at most `arr.length - k`)
2. While `lo < hi`: `mid = lo + (hi - lo) / 2`
3. If `x - arr[mid] > arr[mid+k] - x` → `lo = mid + 1` (right window is better)
4. Else → `hi = mid` (left window is better or tied)
5. Return `arr[lo..lo+k-1]`

- **Time:** O(log(n-k) + k) — binary search + extracting window  
- **Space:** O(k) — result array

## 🎤 How to Explain to the Interviewer
"Since the array is sorted, the k closest elements form a contiguous window. I binary search for the optimal left boundary of this window in the range [0, n-k]. At each midpoint, I compare the distance from x to the left edge of the window versus the right edge: if the left edge is closer (or tied — prefer smaller), I keep or move left; otherwise move right. This runs in O(log(n-k)) for the search plus O(k) to extract the result. Edge cases: x smaller than all elements returns first k; x larger than all returns last k; ties prefer the smaller element."

## 🔑 Pattern & Mnemonic
**Binary search on answer space** — search for the window's left boundary, not for x itself.

Mnemonic: *"Binary search the window start. Compare left-edge vs right-edge distances."*

## ⚠️ Pitfalls
- `hi` should be `arr.length - k`, not `arr.length - 1` (window must fit)
- Comparison is `x - arr[mid] > arr[mid+k] - x` (note: > not >=, because ties prefer the smaller/left)
- The comparison uses `arr[mid+k]` (the element just outside the window), not `arr[mid+k-1]`
- Returning indices instead of values — return `arr[lo]` to `arr[lo+k-1]`

## ✍️ Your turn
1. `int lo = 0, hi = arr.length - k`
2. Binary search: while lo < hi, mid = lo+(hi-lo)/2
3. If `x - arr[mid] > arr[mid+k] - x`: lo = mid+1; else hi = mid
4. Extract `Arrays.copyOfRange(arr, lo, lo+k)` (already sorted)
5. Dry-run `arr=[1,2,3,4,5], k=4, x=-1` in your notebook — confirm first 4 elements are returned
