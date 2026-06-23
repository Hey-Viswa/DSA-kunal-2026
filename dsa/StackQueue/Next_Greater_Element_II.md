# Next Greater Element II
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP075
> **Companies:** Amazon, Uber
> **LeetCode:** [next-greater-element-ii](https://leetcode.com/problems/next-greater-element-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a circular integer array `nums` (the next element of `nums[n-1]` is `nums[0]`), return an array where `result[i]` is the next greater element for `nums[i]`. If no greater element exists in the circular traversal, output -1.

## 🧠 Intuition & Visualization
Simulate circular traversal by iterating `2n` times (index `i % n`). Use a monotonic decreasing stack that stores **indices**.

`nums = [1, 2, 1]`, n=3:

| i (0 to 2n-1) | i%n | num | stack (indices) | Action |
|---------------|-----|-----|-----------------|--------|
| 0 | 0 | 1 | [] | push 0 → [0] |
| 1 | 1 | 2 | [0] | 2>1, pop 0 → result[0]=2, push 1 → [1] |
| 2 | 2 | 1 | [1] | 1<2, push 2 → [1,2] |
| 3 | 0 | 1 | [1,2] | 1≤1 (top is idx 2, val 1), no pop; 1<2 (top is idx 1, val 2), no pop |
| 4 | 1 | 2 | [1,2] | 2>1 (idx 2), pop → result[2]=2. 2=2 (idx 1), no pop |
| 5 | 2 | 1 | [1] | no change |

Result: `[2, -1, 2]`

## 🐌 Brute Force
For each index i, scan forward (circularly) until a greater element is found or we've gone full circle.  
**Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Monotonic stack with 2× pass**  
1. Initialize `result` array with -1.
2. Use a stack of indices (monotonic decreasing by value).
3. Loop `i` from 0 to `2n-1`: use `nums[i % n]`.
   - While stack not empty and `nums[stack.top()] < nums[i % n]`: pop index, set `result[popped] = nums[i % n]`.
   - If `i < n`: push `i % n` onto stack (don't push on second pass to avoid duplicates).
4. Return result.  
**Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"For a circular array, each element's next greater might be behind it. I simulate the circle by iterating twice (2n iterations using i%n). I use a monotonic decreasing stack of indices. On first pass I push indices; on second pass I only pop to fill answers but don't push. When the current element is greater than the stack's top element, I pop and assign the answer. Elements remaining in the stack after 2n iterations have no greater element, so they stay -1. O(n) time and space."

## 🔑 Pattern & Mnemonic
**Pattern:** Monotonic stack + double-pass for circular array  
**Mnemonic:** "Go around twice — first pass fills stack, second pass resolves those that wrap around."

## ⚠️ Pitfalls
- Only push to stack when `i < n` (first pass only) — otherwise you'd add duplicate indices.
- Store indices in the stack, not values — you need the index to fill `result`.
- Remaining stack elements after 2n loops stay -1 — don't post-process them; initialize result with -1.
- Condition: pop when `nums[stack.top()] < nums[i % n]` (strictly less, not ≤).

## ✍️ Your turn
1. `int n = nums.length; int[] result = new int[n]; Arrays.fill(result, -1);`
2. `Deque<Integer> stack = new ArrayDeque<>();`
3. Loop `i` from 0 to `2*n - 1`: check stack and pop while current > top's value.
4. Only push when `i < n`.
5. Return result. Dry-run `[5, 4, 3, 2, 1]` (no element has greater, all -1) and `[1, 2, 3, 4, 3]` in your notebook.
