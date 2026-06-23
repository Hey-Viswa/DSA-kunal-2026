# String Compression

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Strings` · **ID:** AP039
> **Companies:** Unspecified
> **LeetCode:** [string-compression](https://leetcode.com/problems/string-compression/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a character array `chars`, compress it in-place: consecutive identical characters are replaced by the character followed by its count (if count > 1). Return the new length of the array. Must use O(1) extra space.

## 🧠 Intuition & Visualization

**Key insight:** Two-pointer technique. `read` pointer scans the input; `write` pointer places compressed output back into the same array. Count consecutive characters at `read`, write the character and its count (digit by digit) at `write`.

**Example:** chars = ['a','a','b','b','c','c','c']

| read group | count | Written at write ptr | write after |
|------------|-------|----------------------|-------------|
| 'a' x2     | 2     | 'a', '2'             | 2           |
| 'b' x2     | 2     | 'b', '2'             | 4           |
| 'c' x3     | 3     | 'c', '3'             | 6           |

Result: ['a','2','b','2','c','3'], length = 6.

## 🐌 Brute Force

Build a compressed string in a StringBuilder, then copy it back into the original array. **Time:** O(n) · **Space:** O(n) (violates O(1) space constraint)

## ⚡ Optimal

**Two-pointer in-place**

- `read = 0`, `write = 0`.
- While `read < n`:
  - Record `chars[read]` as current character.
  - Count how many consecutive times it appears (advance read).
  - Write the character at `write++`.
  - If count > 1, convert count to string, write each digit at `write++`.
- Return `write`.

**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"I use two pointers: `read` walks forward counting consecutive duplicates, `write` places the compressed result back in the same array — always at or behind `read`, so we never overwrite unread data. For each group, I write the character, then if count is more than one, I write each digit of the count separately. Single-character groups don't get a count written. The result length is the final `write` index. Edge cases: single character (no count written), count ≥ 10 (two digits), all distinct characters (no compression)."

## 🔑 Pattern & Mnemonic

**Read/Write two-pointer in-place compression** — write pointer always trails read. Mnemonic: **"Read groups, write char+count, write never overtakes read."**

## ⚠️ Pitfalls

- Count of 1 means NO digit is written — just the character.
- Counts ≥ 10 require multiple digit writes (e.g., 12 → '1', '2').
- The write pointer is always ≤ read pointer since compression never expands for groups of size ≥ 2.
- Return `write` (the new length), not modify-and-return the original array reference.

## ✍️ Your turn

1. Initialize `read = 0`, `write = 0`.
2. While `read < chars.length`: note `chars[read]`, count consecutive occurrences (advance read).
3. Write `chars[write++] = currentChar`.
4. If count > 1: convert to String, write each char (digit) one by one.
5. Dry-run with chars = ['a','b','b','b','b','b','b','b','b','b','b','b','b'] (count=12) in your notebook.
