# Sign of product of array
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q028
> **Companies:** Microsoft
> **LeetCode:** [sign-of-the-product-of-an-array](https://leetcode.com/problems/sign-of-the-product-of-an-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, return `1` if the product of all elements is positive, `-1` if it is negative, and `0` if the product is zero. Do **not** compute the actual product (overflow risk).

## 🧠 Intuition & Visualization
You don't need the actual product — just its **sign**. Key observations:
- Any zero in the array → product is 0
- Count the negatives: even count → positive product; odd count → negative product

**Example:** `nums = [-1, -2, -3, -4, 3, 2, 1]`

| Element | Running negatives | Notes |
|---------|------------------|-------|
| -1      | 1                | negative |
| -2      | 2                | negative |
| -3      | 3                | negative |
| -4      | 4                | negative |
| 3       | 4                | positive |
| 2       | 4                | positive |
| 1       | 4                | positive |

4 negatives (even) → product is positive → return 1.

## 🐌 Brute Force
Actually compute the product using BigInteger or long, but this risks overflow for large arrays with large values.
- **Time:** O(n)  
- **Space:** O(1)

## ⚡ Optimal
**Count zeros and negatives:**
1. If any element is 0 → return 0
2. Count negative elements; if count is odd → return -1; else → return 1

- **Time:** O(n)  
- **Space:** O(1)

**Simplest one-liner:** Track `sign = 1`. For each num: if 0 return 0; if negative, `sign = -sign`. Return sign.

## 🎤 How to Explain to the Interviewer
"Computing the actual product risks integer overflow. Instead, I just track the sign: any zero makes the product zero. For negatives, two negatives make a positive, so I count negative numbers — if the count is odd the product is negative, otherwise positive. I iterate once through the array, maintaining a running sign that flips on each negative. O(n) time, O(1) space. Edge cases: a single zero → 0, all positives → 1, all negatives (even count) → 1, single negative → -1."

## 🔑 Pattern & Mnemonic
**Track sign, not value** — avoid overflow by caring only about zero/positive/negative, not magnitude.

Mnemonic: *"Zero beats all. Negatives cancel in pairs. Odd negatives = negative."*

## ⚠️ Pitfalls
- Computing actual product — overflow for large n with values like 100
- Forgetting to check for zero before counting negatives
- `signFunc(n)` in the LeetCode problem signature is just the function you implement; don't confuse with Java's `Math.signum`
- Array with a single element: if it's negative return -1, zero return 0, positive return 1

## ✍️ Your turn
1. Initialize `sign = 1`
2. For each num: if `num == 0` return 0; if `num < 0`, `sign = -sign`
3. Return sign
4. Dry-run `[-1, 1, -1, 4, 3, -2]` in your notebook — track sign flips and final answer
