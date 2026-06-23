# Single Number
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q066
> **Companies:** Atlassian
> **LeetCode:** [single-number](https://leetcode.com/problems/single-number/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a non-empty array of integers where every element appears exactly twice **except one**, find that single element. Must run in O(n) time and O(1) extra space.

## 🧠 Intuition & Visualization
XOR is the key: `a XOR a = 0`, `a XOR 0 = a`, and XOR is commutative/associative. XOR all elements together — paired elements cancel, leaving only the single one.

nums = [4, 1, 2, 1, 2]

| Step | XOR result | Explanation |
|------|------------|-------------|
| start | 0 | |
| XOR 4 | 4 | |
| XOR 1 | 5 (101) | |
| XOR 2 | 7 (111) | |
| XOR 1 | 6 (110) | cancels first 1 |
| XOR 2 | 4 (100) | cancels first 2 |
| result | **4** | only the single number |

## 🐌 Brute Force
Sort and look for the element with no pair, or use a HashMap to count occurrences.
**Time:** O(n log n) sort or O(n) hashmap · **Space:** O(1) or O(n)

## ⚡ Optimal (XOR)
XOR all elements. Duplicates cancel out; only the single element remains.
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The key insight is XOR: any number XOR itself is 0, and XOR with 0 leaves a number unchanged. Since every element except one appears twice, XOR-ing all elements together causes all pairs to cancel, leaving only the single number. Time O(n), space O(1). This is the classic bit manipulation trick for this problem. Edge case: single element array — XOR of just that element is itself, which is correct."

## 🔑 Pattern & Mnemonic
**XOR all elements: pairs cancel (a⊕a=0), single survives (a⊕0=a).**
Mnemonic: "XOR is a cancellation machine for duplicates."

## ⚠️ Pitfalls
- Only works when every duplicate appears exactly twice — not for triplicates (needs different approach).
- Don't confuse with "Single Number II" (every element appears 3 times except one) which needs bit counting.
- XOR of negative numbers works fine in two's complement.

## ✍️ Your turn
1. Initialize `result = 0`.
2. For each `num` in `nums`: `result ^= num`.
3. Return `result`.
4. Dry-run [2,2,1] → expect 1.
5. Think about: what if every element appears 3 times? How would XOR alone fail?
