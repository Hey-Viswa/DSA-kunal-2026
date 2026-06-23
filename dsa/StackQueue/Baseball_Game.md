# Baseball Game
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `StackQueue` · **ID:** Q097
> **Companies:** GoldmanSachs
> **LeetCode:** [baseball-game](https://leetcode.com/problems/baseball-game/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a list of string operations representing a baseball game's scoring: integers add that score, "+" adds the sum of the last two scores, "D" doubles the last score, "C" invalidates the last score. Return the sum of all final valid scores.

## 🧠 Intuition & Visualization
A stack naturally models this — push valid scores, pop on "C".

| Op  | Stack before | Action          | Stack after |
|-----|-------------|-----------------|-------------|
| "5" | []          | push 5          | [5]         |
| "2" | [5]         | push 2          | [5,2]       |
| "C" | [5,2]       | pop             | [5]         |
| "D" | [5]         | push 5*2=10     | [5,10]      |
| "+" | [5,10]      | push 5+10=15    | [5,10,15]   |

Sum = 5+10+15 = 30.

## 🐌 Brute Force
Same as optimal — there's only one natural approach. Simulate with an array or stack.

## ⚡ Optimal
**Stack simulation:**
1. For each op: if integer → push; if "C" → pop; if "D" → push top*2; if "+" → push top + second-top.
2. Return sum of all elements in stack.

**Time: O(n)** / **Space: O(n)**.

## 🎤 How to Explain to the Interviewer
"This is a clean stack simulation. I maintain a stack of valid scores. Each integer gets pushed. 'C' pops the top (invalidates last score). 'D' peeks the top and pushes its double. '+' peeks the top two and pushes their sum. At the end I sum the entire stack. Time O(n), space O(n). Edge cases: the input is guaranteed valid so I don't need to guard against underflow, but in practice I'd confirm 'C' and 'D' always have at least one element and '+' always has at least two."

## 🔑 Pattern & Mnemonic
**"Stack as scoreboard"** — operations that reference recent history → stack. Mnemonic: *last-in means most recent score — that's exactly a stack.*

## ⚠️ Pitfalls
- "+" accesses second-from-top — peek carefully (don't pop then push back; read top two first).
- Parse strings vs integers carefully — "+" and "C" and "D" are special, everything else is a number.
- Negative scores are valid integers.
- Don't mutate the input array.

## ✍️ Your turn
1. Initialize an empty stack (list).
2. Iterate through ops: parse each string — if isdigit (or negative), push int; if "C" pop; if "D" push stack[-1]*2; if "+" push stack[-1]+stack[-2].
3. Return sum(stack).
5. Dry-run ["5","2","C","D","+"] in your notebook.
