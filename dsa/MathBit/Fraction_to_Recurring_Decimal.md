# Fraction to Recurring Decimal
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MathBit` · **ID:** Q107
> **Companies:** GoldmanSachs
> **LeetCode:** [fraction-to-recurring-decimal](https://leetcode.com/problems/fraction-to-recurring-decimal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two integers `numerator` and `denominator`, return the fraction as a string. If the decimal part is repeating, enclose the repeating part in parentheses. E.g., 1/3 → "0.(3)", 1/6 → "0.1(6)", 7/12 → "0.58(3)".

## 🧠 Intuition & Visualization
Simulate long division. Track remainders in a map. When a remainder repeats, we've found the cycle start.

1 / 6:
| step | remainder | digit | remainder seen at |
|------|-----------|-------|-------------------|
| int  | 1%6=1     | "0."  | map: {}           |
| 1×10=10, 10/6=1 | rem=4 | "1"  | map: {1→pos 2}    |
| 4×10=40, 40/6=6 | rem=4 | "6"  | rem 4 seen at pos 3 → cycle! |

Insert "(" at stored position, append ")" at end → "0.1(6)".

## 🐌 Brute Force
No simpler approach — the structure of the problem requires detecting the remainder cycle.

## ⚡ Optimal
**Long division simulation with remainder map:**
1. Handle sign separately; work with absolute values.
2. Build integer part: `num / den`.
3. If remainder == 0: done.
4. Else start decimal: loop — `remainder *= 10`; digit = `remainder / den`; `remainder %= den`.
5. If remainder seen before: insert "(" at that stored index, append ")".
6. Else: store (remainder → current position in decimal string), append digit.

**Time: O(denominator)** (remainder cycles within [0, den-1]) / **Space: O(denominator)**.

## 🎤 How to Explain to the Interviewer
"I simulate long division just like pencil-and-paper. The integer part is straightforward. For the decimal, I track each remainder in a hash map with its index in the result string. If I see a remainder that appeared before, I've detected the cycle — I insert a parenthesis at the stored position. If remainder becomes 0, it terminates cleanly. I handle the sign upfront by XOR-ing the signs. Time is O(denominator) since remainders are in [0, den-1] so the cycle length is bounded. Edge cases: negative numbers, denominator=1, numerator=0."

## 🔑 Pattern & Mnemonic
**"Long division + remainder fingerprint map"**. Mnemonic: *if you've seen this remainder before, you've entered a loop — close the parenthesis.*

## ⚠️ Pitfalls
- Handle sign: result is negative iff exactly one of num/den is negative.
- Use long arithmetic — numerator/denominator can be INT_MIN → overflow on abs().
- numerator = 0 → return "0".
- The map stores the index in the decimal string where that remainder first appeared.

## ✍️ Your turn
1. Handle zero and sign.
2. Build integer part with abs values.
3. Collect remainder; if 0 return.
4. Loop: remainder*=10; digit=rem/den; rem%=den; check map, insert "(" or record.
5. Return result with ")" appended.
- Dry-run 1/3 and 1/7 in your notebook — trace the long division and map.
