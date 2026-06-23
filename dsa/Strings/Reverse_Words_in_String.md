# Reverse Words in String

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP036
> **Companies:** Unspecified
> **LeetCode:** [reverse-words-in-a-string](https://leetcode.com/problems/reverse-words-in-a-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a string `s`, reverse the order of its words. Words are separated by spaces. The result should have a single space between words and no leading/trailing spaces, even if the input has multiple spaces.

## 🧠 Intuition & Visualization

**Key insight:** Split on whitespace (handles multiple spaces), collect non-empty tokens, then join them in reverse order.

**Example:** s = `"  the sky is blue  "`

| Step | Result |
|------|--------|
| Split & filter empty | ["the", "sky", "is", "blue"] |
| Reverse list | ["blue", "is", "sky", "the"] |
| Join with " " | "blue is sky the" |

## 🐌 Brute Force

Split the string by single space, filter out empty strings (caused by multiple spaces), reverse the array, join with a single space. **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal

**In-place two-pointer (for char arrays — interview follow-up):**

1. Trim leading/trailing spaces and collapse internal multiple spaces.
2. Reverse the entire char array.
3. Reverse each individual word (between spaces).

This avoids extra string allocation (possible in languages with mutable char arrays).

**Time:** O(n) · **Space:** O(1) extra (O(n) for the output string itself)

## 🎤 How to Explain to the Interviewer

"The straightforward solution splits the string by whitespace, filters empty tokens (handling multiple spaces), reverses the token list, and joins with a single space — clean and O(n). If the interviewer asks for an in-place approach (say, on a char array), I'd do three reverses: reverse everything, then reverse each word individually. The key insight is that reversing all, then reversing each word restores each word's internal order while flipping their positions. Edge cases: all spaces in input, single word, leading/trailing spaces."

## 🔑 Pattern & Mnemonic

**Reverse-all then reverse-each** — classic two-reverse trick. Mnemonic: **"Flip the sentence, flip each word back."**

Same trick used in: rotate array, rotate string.

## ⚠️ Pitfalls

- Input may have multiple consecutive spaces — filter empty strings after split.
- Leading/trailing spaces must be stripped from the output.
- `String.split(" ")` alone doesn't handle multiple spaces; use `split("\\s+")` in Java or `trim()` + `split`.
- Edge case: string with only spaces should return `""`.

## ✍️ Your turn

1. Trim the input string.
2. Split by one-or-more whitespace (`\s+`).
3. Iterate the token array from end to start, building the result.
4. Join with a single space.
5. Dry-run with s = `"a good   example"` in your notebook — verify output is `"example good a"`.
