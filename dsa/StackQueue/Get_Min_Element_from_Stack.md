# Get Min Element from Stack
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP078
> **Companies:** Adobe, Amazon, Google, Intuit, Meta, Nike, Paypal, Salesforce
> **LeetCode:** [min-stack](https://leetcode.com/problems/min-stack/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a stack that supports push, pop, top, and `getMin()` — all in O(1) time. `getMin()` returns the minimum element currently in the stack.

## 🧠 Intuition & Visualization
Maintain a parallel "min stack" that tracks the current minimum at every level of the main stack.

Operations on `MinStack`:

| Operation | main stack | min stack | min stack top (current min) |
|-----------|------------|-----------|----------------------------|
| push(-2) | [-2] | [-2] | -2 |
| push(0) | [-2,0] | [-2,-2] | -2 |
| push(-3) | [-2,0,-3] | [-2,-2,-3] | -3 |
| getMin() | — | — | **-3** |
| pop() | [-2,0] | [-2,-2] | — |
| top() | — | — | **0** |
| getMin() | — | — | **-2** |

The min stack always stores the minimum value *at that depth* — when you pop main stack, pop min stack too.

## 🐌 Brute Force
On each `getMin()` call, scan the entire stack for the minimum.  
**push/pop:** O(1) · **getMin:** O(n) · **Space:** O(n)

## ⚡ Optimal (two stacks)
**Parallel min-stack:**  
- `push(x)`: push x to main stack; push `min(x, minStack.top())` to min stack.
- `pop()`: pop both stacks in sync.
- `top()`: return main stack top.
- `getMin()`: return min stack top.  
**All operations:** O(1) · **Space:** O(n)

**Alternative (single stack with encoding):** Store `2*val - prevMin` when val < prevMin to encode old min in one stack. Saves space but is trick-heavy and harder to implement correctly.

## 🎤 How to Explain to the Interviewer
"The challenge is making getMin() O(1). I use an auxiliary min-stack that mirrors the main stack. At every push, I push the minimum of the new value and the current minimum onto the min-stack. Popping both stacks in sync keeps them consistent. getMin() is simply the top of the min-stack. This is O(1) for all operations and O(n) space. There's a more space-efficient single-stack encoding trick using `2*x - prevMin` but I'd only use that if the interviewer asks for O(1) extra space."

## 🔑 Pattern & Mnemonic
**Pattern:** Parallel auxiliary stack tracking running minimum  
**Mnemonic:** "Two stacks in lockstep — the shadow stack always knows the current floor."

## ⚠️ Pitfalls
- Min stack top must store the minimum *at the current depth*, not just new minimums.
- Always push to min stack even if the new value is not a new minimum (push current min again).
- Pop both stacks on every pop — never pop just one.
- Don't mix up `top()` (main stack) and `getMin()` (min stack).

## ✍️ Your turn
1. Declare `Deque<Integer> stack` and `Deque<Integer> minStack`.
2. `push(x)`: `stack.push(x)`; `minStack.push(minStack.isEmpty() ? x : Math.min(x, minStack.peek()))`.
3. `pop()`: `stack.pop(); minStack.pop();`
4. `top()`: `return stack.peek();`
5. `getMin()`: `return minStack.peek();` Dry-run push(5), push(3), push(7), getMin(), pop(), getMin() in your notebook.
