# Valid Stack Sequence
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** Q035
> **Companies:** Microsoft
> **LeetCode:** [valid-stack-sequence](https://leetcode.com/problems/validate-stack-sequences/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two sequences `pushed` and `popped` of distinct values, return `true` if and only if this could be the result of a sequence of push and pop operations on an initially empty stack. (LeetCode 946 — Validate Stack Sequences)

## 🧠 Intuition & Visualization
Simulate: use an auxiliary stack. Push elements from `pushed` one by one. After each push, while the stack's top equals the current expected pop value, pop it and advance the pop pointer.

Example: `pushed = [1,2,3,4,5]`, `popped = [4,5,3,2,1]`

| Action | Stack | pop_idx |
|--------|-------|---------|
| push 1 | [1] | 0 (expect 4) |
| push 2 | [1,2] | 0 |
| push 3 | [1,2,3] | 0 |
| push 4 | [1,2,3,4] | 0 → top=4, match → pop, idx→1 |
| pop 4 | [1,2,3] | 1 (expect 5) |
| push 5 | [1,2,3,5] | 1 → top=5, match → pop, idx→2 |
| pop 5 | [1,2,3] | 2 (expect 3) → top=3, match → pop... |
| ... | [] | 5 |

Stack empty at end → return true.

## 🐌 Brute Force
Try all possible push/pop interleavings using recursion/backtracking. Exponential time.
- **Time:** O(n × 2^n)
- **Space:** O(n)

## ⚡ Optimal
Greedy simulation with one auxiliary stack.
- **Time:** O(n)
- **Space:** O(n) for the simulation stack

Steps:
1. Use a stack and `pop_idx = 0`.
2. For each element in `pushed`: push it.
3. While stack is not empty and `stack.top() == popped[pop_idx]`: pop and increment `pop_idx`.
4. At end, return `stack.isEmpty()`.

## 🎤 How to Explain to the Interviewer
"We need to verify if a given pop sequence is achievable from a given push sequence. The insight is to greedily simulate: push elements one by one, and after each push, check if we can immediately pop (if the stack's top matches the next expected pop). We keep doing this until the top no longer matches. If the simulation consumes all pops by the end, the stack will be empty and the sequence is valid. This is O(n) time and O(n) space for the stack. Edge case: if `pushed` and `popped` don't have the same set of elements, it's always false."

## 🔑 Pattern & Mnemonic
**Greedy simulation — push all, pop whenever top matches**
Mnemonic: "Push eagerly, pop greedily when the time is right."

## ⚠️ Pitfalls
- Forgetting to check stack emptiness before accessing top.
- Not looping the inner while — a single if check misses consecutive pops after one push.
- Edge: empty input arrays → return true.
- Assuming elements are the same set — the problem guarantees distinct values.

## ✍️ Your turn
1. Initialize an empty stack and `pop_idx = 0`.
2. Iterate through `pushed`: push each element.
3. Inner while: while stack non-empty and `stack.peek() == popped[pop_idx]`, pop and `pop_idx++`.
4. After loop, check if stack is empty.
5. Dry-run `pushed=[1,2,3,4,5]`, `popped=[4,3,5,1,2]` → expected false. Trace in notebook.
