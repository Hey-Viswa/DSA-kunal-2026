# Pow xn
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP007
> **Companies:** Unspecified
> **LeetCode:** [pow-x-n](https://leetcode.com/problems/pow-x-n/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement pow(x, n): compute x raised to the power n (x^n). n can be negative, and x is a double.

## 🧠 Intuition & Visualization
**Fast Exponentiation (Binary Exponentiation)**: Instead of multiplying x n times, observe that x^n = (x²)^(n/2). This halves the problem at each step — O(log n) multiplications total.

If n is odd: `x^n = x * x^(n-1)`. If n is even: `x^n = (x^(n/2))^2`.

| Call | x | n | Result |
|------|---|---|--------|
| pow(2, 10) | 2 | 10 | (2^5)^2 |
| pow(2, 5) | 2 | 5 | 2 * (2^4) |
| pow(2, 4) | 2 | 4 | (2^2)^2 |
| pow(2, 2) | 2 | 2 | (2^1)^2 |
| pow(2, 1) | 2 | 1 | 2 * (2^0) |
| pow(2, 0) | 2 | 0 | 1 |

2^10 = 1024 in just 4 multiplications instead of 9.

## 🐌 Brute Force
Multiply x by itself n times in a loop.
- **Time:** O(n) · **Space:** O(1) — but n can be up to 2^31, which is too slow.

## ⚡ Optimal
**Binary Exponentiation (Recursive or Iterative)**:
- Recursive: base case n=0 returns 1; if n is even return pow(x*x, n/2); if n is odd return x * pow(x, n-1).
- Iterative: use bits of n; if current bit is 1, multiply result by x; square x; shift n right.
- Handle negative n: compute pow(1/x, -n).
- **Time:** O(log n) · **Space:** O(log n) recursive / O(1) iterative

## 🎤 How to Explain to the Interviewer
"We need to compute x to the power n efficiently. Naive O(n) loop is too slow for large n. The key insight is that x^n equals (x squared) to the n/2 — we can halve the exponent each step, giving O(log n) multiplications. For odd n, we peel off one factor of x first. For negative n, we invert x and negate n. I need to be careful about integer overflow when n = Integer.MIN_VALUE — negating it overflows, so I handle that with long. Time is O(log n), space is O(log n) for the recursion stack or O(1) iteratively."

## 🔑 Pattern & Mnemonic
**Divide and Conquer on exponent** — square x, halve n.
Mnemonic: **HALF** — Halve exponent, And square base, Loop (or recurse), Finally multiply if odd.

## ⚠️ Pitfalls
- Negative n: `pow(x, -n) = pow(1/x, n)` — don't forget this case.
- `n = Integer.MIN_VALUE` (-2^31): negating it overflows in 32-bit int → cast to long first.
- `x = 0` with `n < 0` is undefined — check constraints.
- Even/odd check: use `n % 2 != 0` (or `n & 1`) for the odd branch.

## ✍️ Your turn
1. Handle negative n: `if n < 0 { x = 1/x; n = -n }` (use long for n).
2. Base case: `if n == 0 return 1`.
3. If n is even: `return pow(x*x, n/2)`.
4. If n is odd: `return x * pow(x, n-1)`.
5. Dry-run pow(3, 5) in your notebook, writing out each recursive call and its return value.
