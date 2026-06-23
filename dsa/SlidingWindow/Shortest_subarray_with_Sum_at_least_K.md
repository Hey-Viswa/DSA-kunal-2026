# Shortest subarray with Sum at least K
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `SlidingWindow` · **ID:** Q095
> **Companies:** GoldmanSachs
> **LeetCode:** [shortest-subarray-with-sum-at-least-k](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums` (can contain negatives) and integer `k`, return the length of the shortest contiguous subarray whose sum is at least `k`. Return -1 if no such subarray exists.

## 🧠 Intuition & Visualization
Negatives break the two-pointer sliding window trick. The key insight: compute prefix sums `P[0..n]`, then for each j we want the largest i < j with `P[j] - P[i] >= k` (i.e., `P[i] <= P[j] - k`) and j-i minimized. Use a **monotonic deque** on prefix sum indices.

| idx | 0 | 1 | 2 | 3 | 4 |
|-----|---|---|---|---|---|
| nums | - | 2 | -1 | 2 | - |
| P   | 0 | 2 | 1 | 3 | - |

Deque stores indices of increasing P values. For each j: pop front while `P[j] - P[deque.front] >= k` (record length, pop — larger i can only give longer subarrays). Pop back while `P[deque.back] >= P[j]` (useless since j is closer and smaller prefix).

## 🐌 Brute Force
All pairs (i, j): compute subarray sum, check ≥ k. Track minimum length. **Time: O(n²)** / **Space: O(1)**. Fails for large n.

## ⚡ Optimal
**Prefix sum + monotonic deque:**
1. Build prefix array P of size n+1.
2. Maintain a deque of indices where P is strictly increasing.
3. For each j from 0 to n: while deque non-empty and `P[j] - P[deque.front] >= k`, update answer with `j - deque.popleft()`. Then while deque non-empty and `P[deque.back] >= P[j]`, pop back. Push j.
4. Return answer or -1.

**Time: O(n)** / **Space: O(n)** — each index pushed and popped at most once.

## 🎤 How to Explain to the Interviewer
"The array has negatives, so a simple sliding window won't work — shrinking doesn't guarantee a smaller sum. My approach uses prefix sums: subarray(i,j) sum = P[j] - P[i]. I want the closest i (largest i) where P[i] ≤ P[j] - k. A monotonic increasing deque on prefix sums lets me efficiently find the leftmost qualifying i. For each j, I pop from the front while the condition holds — those i's can never give a shorter window for any future j. I pop from the back when P[j] is smaller, making those indices useless. Total O(n) time, O(n) space. Edge case: all positives — still works. All negatives with no valid window — return -1."

## 🔑 Pattern & Mnemonic
**"Prefix sum + monotonic deque"** — used when negatives break sliding window. Mnemonic: *when negatives lurk, deque the prefix, not the raw array.*

## ⚠️ Pitfalls
- Don't confuse with "subarray sum equals k" (hash map) — this is "at least k" with negatives, needs deque.
- Prefix array is size n+1 (P[0] = 0).
- Pop front only when condition is met, not greedily — otherwise you miss valid windows.
- Integer overflow: use `long` for prefix sums if values are large.

## ✍️ Your turn
1. Build prefix array P[0..n] where P[0]=0, P[i]=P[i-1]+nums[i-1].
2. Initialize deque and ans = INT_MAX.
3. For j from 0 to n: pop-front loop → pop-back loop → push j.
4. Return ans == INT_MAX ? -1 : ans.
5. Dry-run nums=[2,-1,2], k=3 in your notebook — trace deque state each step.
