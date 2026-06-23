# Minimum Partitioning
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP174
> **Companies:** Adobe, Amazon, Deshaw, Linkedin, Meta, Uber
> **LeetCode:** [partitioning-into-minimum-number-of-deci-binary-numbers](https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `n` representing a non-negative integer, return the minimum number of positive deci-binary numbers (each digit is 0 or 1) needed to sum to `n`. (LeetCode 1689.) Note: also related to the "Minimum Subset Sum Difference" problem — see pitfalls.

## 🧠 Intuition & Visualization
A deci-binary number has only digits 0 and 1 in each position. To build digit `d` at any position, you need exactly `d` numbers that have a 1 in that position. So the answer is simply the **maximum digit** in `n`.

**Example: n = "32"**

| Digit position | Digit | Ones needed |
|----------------|-------|-------------|
| Tens | 3 | 3 ones at tens place |
| Units | 2 | 2 ones at units place |

Max digit = 3. We need 3 deci-binary numbers:  
11, 11, 10 → sum = 32. ✓

**Example: n = "82734"** → max digit is 8 → answer = 8.

## 🐌 Brute Force
Try all combinations of deci-binary numbers — combinatorial explosion. **Time: exponential / Space: large.** Not practical.

## ⚡ Optimal
**Greedy / Observation — O(len) single pass.**
- Iterate through each character digit of `n`.
- Track the maximum digit seen.
- Return the maximum digit as an integer.

**Time: O(L) where L = length of string / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"The insight is that each deci-binary number contributes at most 1 to each digit position. So to reach a digit of value d in any column, we need at least d deci-binary numbers. The bottleneck is the largest digit in n. I scan the string once, tracking the maximum digit, and return it. Time O(L), space O(1). Edge cases: n='0' returns 0, n consisting of all 1s returns 1."

## 🔑 Pattern & Mnemonic
**Answer = max digit in the string.** Mnemonic: "The tallest column of bricks determines how many layers you need."

## ⚠️ Pitfalls
- Overthinking it as a DP problem — the observation makes it trivial.
- Forgetting the input is a string, not an integer (digits are characters).
- If the problem is instead "Minimum Subset Sum Difference" (partition array into 2 subsets), the approach is entirely different — 0/1 Knapsack DP. Read the problem carefully.
- Edge case: n = "0" → 0 (if allowed), but LeetCode constraints say n has no leading zeros and is at least "1".

## ✍️ Your turn
1. Initialize `maxDigit = 0`.
2. Iterate over each char in string `n`; update `maxDigit = max(maxDigit, char - '0')`.
3. Return `maxDigit`.
4. Edge case: if all digits are 1, result is 1.
5. Dry-run "82734" in your notebook: trace max digit through each character.
