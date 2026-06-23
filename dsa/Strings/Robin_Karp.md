# Robin Karp

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP043
> **Companies:** Unspecified
> **LeetCode:** [find-the-index-of-the-first-occurrence-in-a-string](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Implement the Rabin-Karp string search algorithm: given text `T` and pattern `P`, find all (or the first) occurrence(s) of `P` in `T` using rolling hash. The canonical LeetCode equivalent is LC 28 — "Find the Index of the First Occurrence in a String."

## 🧠 Intuition & Visualization

**Key insight:** Compute a hash of the pattern. Then use a rolling (sliding) hash over windows of length |P| in T — add the new character's contribution, remove the oldest character's contribution in O(1). Only do full character comparison when hashes match (to handle collisions).

**Rolling hash for base=31, mod=10^9+7, P="abc", T="xabcy":**

| Window | Hash computation (simplified) | Equals hash(P)? | Verify chars? |
|--------|-------------------------------|-----------------|---------------|
| "xab"  | hash_xab                      | No              | —             |
| "abc"  | roll: remove 'x', add 'c'     | Yes             | Compare → match at idx 1 |
| "bcy"  | roll: remove 'a', add 'y'     | No              | —             |

## 🐌 Brute Force

Compare pattern against every window of size |P| in T directly. **Time:** O(n·m) · **Space:** O(1)

## ⚡ Optimal

**Rabin-Karp Rolling Hash**

- Choose a base (e.g., 31) and modulus (large prime, e.g., 10^9+7).
- Compute `hashP` for pattern; compute `hashW` for the first window of T.
- Slide the window: `hashW = (hashW - T[i] * pow(base, m-1)) * base + T[i+m]` (mod p).
- When `hashW == hashP`, verify by actual string comparison (to avoid false positives from collisions).

**Time:** O(n + m) average, O(n·m) worst case (with many hash collisions) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"Rabin-Karp converts pattern matching into arithmetic. I hash the pattern and then maintain a rolling hash over every window of the same length in the text — removing the contribution of the departing character and adding the new character in O(1) per step. When the window hash matches the pattern hash, I do a full character comparison to confirm (handles hash collisions). Average case is O(n+m). Worst case degrades to O(n·m) if every window causes a collision, which is avoided with a good hash function or double hashing. This is very useful when searching for multiple patterns simultaneously."

## 🔑 Pattern & Mnemonic

**Rolling hash / sliding window over a hash** — "roll the fingerprint, match only on collision." Mnemonic: **"Subtract old, multiply, add new — O(1) hash slide."**

## ⚠️ Pitfalls

- Hash collisions: always verify with actual character comparison on a hash match.
- Negative hash values when subtracting: add modulus before taking mod — `((hash - val) % mod + mod) % mod`.
- Precompute `base^(m-1) % mod` for the removal step.
- With large alphabets, choose base > max character value.

## ✍️ Your turn

1. Choose base = 31, mod = 1_000_000_007.
2. Compute hash of pattern (use polynomial hashing: `h = sum(ch * base^i) % mod`).
3. Compute hash of first window of T the same way.
4. Slide: at each step, remove contribution of leftmost char, add contribution of new rightmost char.
5. On hash match, do character-by-character verification.
6. Dry-run with T = "abcabc", P = "bca" in your notebook — trace hash values at each window.
