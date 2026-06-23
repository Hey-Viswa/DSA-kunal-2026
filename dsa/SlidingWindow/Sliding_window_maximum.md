# Sliding Window Maximum

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `SlidingWindow` · **ID:** Q074
> **Companies:** Amazon, Atlassian, Directi, Flipkart, Google, Microsoft
> **LeetCode:** [sliding-window-maximum](https://leetcode.com/problems/sliding-window-maximum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an integer array `nums` and a sliding window of size `k`, find the maximum value in each window as it slides from left to right. Return an array of all maximums (output has `n - k + 1` elements).

## 🧠 Intuition & Visualization

The key insight: you need to efficiently track the maximum in a window that gains one element on the right and loses one on the left. A **monotonic decreasing deque** (double-ended queue) stores indices of "useful" candidates — an element is useless if it's smaller than a newer element (will never be maximum while the newer one is in window).

Dry run: `nums = [1, 3, -1, -3, 5, 3, 6, 7]`, k = 3

| i | nums[i] | deque (indices) | deque values | window max |
|---|---------|-----------------|--------------|------------|
| 0 | 1 | [0] | [1] | — |
| 1 | 3 | [1] | [3] | — (pop 0 since 1<3) |
| 2 | -1 | [1,2] | [3,-1] | **3** |
| 3 | -3 | [1,2,3] | [3,-1,-3] | **3** |
| 4 | 5 | [4] | [5] | **5** (pop all < 5) |
| 5 | 3 | [4,5] | [5,3] | **5** |
| 6 | 6 | [6] | [6] | **6** |
| 7 | 7 | [7] | [7] | **7** |

## 🐌 Brute Force

- For each window position `[i, i+k-1]`, scan all `k` elements and find max.
- **Time:** O(n*k) · **Space:** O(1) extra

## ⚡ Optimal

**Technique:** Monotonic decreasing deque of indices.

1. Maintain a deque storing indices in decreasing order of `nums[index]`.
2. For each new index `i`:
   - Remove from back any index `j` where `nums[j] <= nums[i]` (they can never be max while `i` is in window).
   - Add `i` to back.
   - Remove from front if front index is outside window (`front < i - k + 1`).
   - Once `i >= k-1`, record `nums[deque.front()]` as the window max.

**Time:** O(n) — each element pushed/popped at most once · **Space:** O(k)

## 🎤 How to Explain to the Interviewer

"We want the maximum of a sliding window efficiently. A brute force rescans k elements per window giving O(nk). The insight is to use a monotonic decreasing deque of indices: we only keep indices that could be the maximum of some future window. When we add a new element, we pop smaller elements from the back since they're dominated. We pop the front when it falls out of the window. The front always gives the current max. Every element is pushed and popped at most once, so the total time is O(n). Space is O(k) for the deque."

## 🔑 Pattern & Mnemonic

**Monotonic deque = sliding window extremum**: "Deque stores decreasing window candidates — trash the losers from the back, evict the expired from the front."

## ⚠️ Pitfalls

- Deque stores **indices**, not values (needed to check if front is expired).
- Pop condition is `<=` not `<` — equal elements are also dominated by newer ones.
- Window has size exactly `k`; output starts only when `i >= k-1`.
- Edge case: `k = 1` → every element is its own maximum.

## ✍️ Your turn

1. Initialize an empty deque and result list.
2. Iterate `i` from 0 to n-1: pop back while `nums[deque.back()] <= nums[i]`, then add `i`.
3. Pop front if `deque.front() < i - k + 1`.
4. When `i >= k-1`, append `nums[deque.front()]` to result.
5. Dry-run `[2,1,5,3,6,4,8,2]` with `k=3` in your notebook — trace deque after each step.
