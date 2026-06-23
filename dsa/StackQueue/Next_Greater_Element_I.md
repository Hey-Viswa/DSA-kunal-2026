# Next Greater Element I
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `StackQueue` · **ID:** AP070
> **Companies:** Amazon, Apple, Google, Meta, Microsoft, Morganstanley, Oracle, Swiggy
> **LeetCode:** [next-greater-element-i](https://leetcode.com/problems/next-greater-element-i/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are given two integer arrays `nums1` and `nums2`, where `nums1` is a subset of `nums2`. For each element in `nums1`, find its next greater element in `nums2` — the first element to the right of that element in `nums2` that is greater. If no such element exists, output -1.

## 🧠 Intuition & Visualization
Use a monotonic decreasing stack on `nums2` to precompute next greater elements, store in a HashMap, then answer queries from `nums1` in O(1).

`nums2 = [1, 3, 4, 2]`

| i | num | stack (top→) | Action | next_greater map |
|---|-----|-------------|--------|-----------------|
| 0 | 1 | [] | push 1 | — |
| 1 | 3 | [1] | 3>1 → pop 1, map[1]=3; push 3 | {1:3} |
| 2 | 4 | [3] | 4>3 → pop 3, map[3]=4; push 4 | {1:3,3:4} |
| 3 | 2 | [4] | 2<4 → push 2 | — |
| end | — | [4,2] | pop remaining → map[4]=-1, map[2]=-1 | {1:3,3:4,4:-1,2:-1} |

Now for `nums1 = [1, 3, 2]` → answers: `[3, 4, -1]`

## 🐌 Brute Force
For each element in `nums1`, find its index in `nums2`, then scan right for the first greater element.  
**Time:** O(m × n) · **Space:** O(1) for output

## ⚡ Optimal
**Monotonic stack + HashMap**  
1. Traverse `nums2` left to right with a monotonic decreasing stack.
2. For each element: while stack top < current element, pop and record `map[popped] = current`.
3. Push current element.
4. After traversal, remaining stack elements → `map[element] = -1`.
5. Answer queries: `result[i] = map.getOrDefault(nums1[i], -1)`.  
**Time:** O(n + m) · **Space:** O(n) for map and stack

## 🎤 How to Explain to the Interviewer
"I precompute the next greater element for every element in nums2 using a monotonic decreasing stack. As I iterate, I pop any stack top that is smaller than the current element — that stack top's next greater is the current element. I store this in a hashmap. Elements still in the stack at the end have no next greater, so they map to -1. Then answering queries from nums1 is just hashmap lookups. Total time O(n+m), space O(n). Since nums1 is a subset of nums2, all nums1 elements are guaranteed to be in the map."

## 🔑 Pattern & Mnemonic
**Pattern:** Monotonic decreasing stack for next greater  
**Mnemonic:** "Stack holds 'waiting' elements — when a taller element arrives, it answers all shorter waiting ones."

## ⚠️ Pitfalls
- Stack stores values (not indices) here since we look up by value in the map.
- After the loop, don't forget to set remaining stack elements to -1 in the map.
- nums1 elements are unique and are a subset of nums2 (per LeetCode constraints) — no need to handle missing keys.
- Don't confuse NGE I (two arrays, no wraparound) with NGE II (single circular array).

## ✍️ Your turn
1. Initialize an empty stack and a `HashMap<Integer, Integer> map`.
2. Iterate through `nums2`: while stack not empty and `stack.peek() < nums2[i]`, pop and put in map with value `nums2[i]`.
3. Push `nums2[i]` onto stack.
4. After loop: drain remaining stack entries with value -1.
5. Build result array for nums1 from map. Dry-run `nums2=[4,1,2]`, `nums1=[1,2]` in your notebook.
