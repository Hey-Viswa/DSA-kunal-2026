# Design a Stack With Increment Operation
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Design` · **ID:** Q067
> **Companies:** Atlassian
> **LeetCode:** [design-a-stack-with-increment-operation](https://leetcode.com/problems/design-a-stack-with-increment-operation/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a stack with a fixed max capacity that supports `push(x)`, `pop()` (returns -1 if empty), and `increment(k, val)` which adds `val` to the bottom `k` elements. All three operations should be efficient.

## 🧠 Intuition & Visualization
The naive approach makes `increment` O(k). The clever approach: use a lazy increment array `inc[]` where `inc[i]` represents the pending increment for index i. When you pop, propagate `inc[i]` to `inc[i-1]`.

Stack state (size=3): push 1,2,3 → stack=[1,2,3], inc=[0,0,0]
After increment(2, 100): inc=[100,100,0] (lazy)

| Op | stack | inc | Note |
|----|-------|-----|------|
| pop() top=3 | [1,2] | [100,100+0,0] | return 3+0=3; propagate inc[2]=0 to inc[1] |
| pop() top=2 | [1] | [100+100,0] | return 2+100=102; propagate inc[1]=100 to inc[0] |
| pop() top=1 | [] | [0] | return 1+200=201 |

## 🐌 Brute Force
For `increment(k, val)`, iterate over bottom min(k, size) elements and add val.
**Time:** O(k) per increment · **Space:** O(maxSize)

## ⚡ Optimal (Lazy Increment)
Maintain a parallel `inc[]` array. `increment(k, val)` just does `inc[min(k,size)-1] += val` (O(1)). During `pop()`, propagate: `inc[top-1] += inc[top]`, return `stack[top] + inc[top]`, reset `inc[top] = 0`.
**Time:** O(1) for all operations · **Space:** O(maxSize)

## 🎤 How to Explain to the Interviewer
"The naive increment is O(k) since we update every bottom-k element. The trick is lazy propagation: store increments in a parallel array inc[], and on increment(k,val) just add val to inc[min(k,size)-1]. The semantics are: when element i is popped, its actual value is stack[i] + inc[i], and we propagate inc[i] to inc[i-1] so lower elements get the accumulated increment. All three operations become O(1). Space is O(maxSize). Edge case: increment when stack is empty (no-op), pop when empty (return -1)."

## 🔑 Pattern & Mnemonic
**Lazy increment array: defer range updates, propagate on pop.**
Mnemonic: "Don't update all elements — just leave a note at the boundary and propagate on exit."

## ⚠️ Pitfalls
- Index for lazy: `inc[min(k, currentSize) - 1]` — must handle case where k > currentSize.
- Propagation on pop: `if (top > 0) inc[top-1] += inc[top]` before returning.
- After propagation, reset `inc[top] = 0`.
- Stack uses 0-indexed array with a `top` pointer.

## ✍️ Your turn
1. Initialize `int[] stack = new int[maxSize]`, `int[] inc = new int[maxSize]`, `int top = 0`.
2. `push(x)`: if `top < maxSize`, `stack[top++] = x`.
3. `pop()`: if empty return -1. `top--; int val = stack[top] + inc[top]; if (top > 0) inc[top-1] += inc[top]; inc[top] = 0; return val`.
4. `increment(k, val)`: if top > 0, `inc[Math.min(k, top) - 1] += val`.
5. Dry-run: push 1,2,3; increment(2,5); pop twice in your notebook.
