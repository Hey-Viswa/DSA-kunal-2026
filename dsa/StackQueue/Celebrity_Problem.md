# Celebrity Problem
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP077
> **Companies:** Amazon, Linkedin, Meta, Microsoft, Phonepe, Salesforce, Uber
> **LeetCode:** [find-the-celebrity](https://leetcode.com/problems/find-the-celebrity/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Among n people (0 to n-1), a celebrity is someone who is known by everyone else but knows nobody. You have access to a function `knows(a, b)` that returns true if person a knows person b. Find the celebrity or return -1 if none exists. Minimize calls to `knows()`.

## 🧠 Intuition & Visualization
**Stack / two-pointer elimination:** if `knows(a, b)` is true, `a` cannot be the celebrity. If false, `b` cannot be the celebrity. Each call eliminates exactly one person.

Elimination walk for n=4 (0,1,2,3):

| candidate | challenger | knows(c, ch)? | eliminate |
|-----------|-----------|---------------|----------|
| 0 | 1 | yes | 0 (knows someone) |
| 1 | 2 | no | 2 (unknown to 1) |
| 1 | 3 | yes | 1 (knows someone) |
| **candidate = 3** | — | — | — |

Now verify candidate 3: everyone knows 3, and 3 knows nobody → celebrity ✓

## 🐌 Brute Force
For each person, verify they know nobody and everyone knows them. O(n²) `knows` calls.  
**Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**Elimination + verification — O(n)**  
1. Start with candidate = 0.
2. For each person i from 1 to n-1: if `knows(candidate, i)` → candidate = i (old candidate can't be celebrity).
3. Verify final candidate: check all others know the candidate AND candidate knows nobody.  
**Time:** O(n) calls to knows · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The key insight is that each `knows(a, b)` call eliminates exactly one person: if a knows b, a can't be the celebrity; if a doesn't know b, b can't be the celebrity. I use a single pass to find the last surviving candidate, then verify them in a second pass. The first pass does n-1 calls, the second does at most 2(n-1) calls — total O(n). This is optimal since we must check everyone at least once. Edge case: always verify the candidate, because the elimination phase only narrows down, it doesn't confirm."

## 🔑 Pattern & Mnemonic
**Pattern:** Two-phase elimination — narrow then verify  
**Mnemonic:** "Survivor of knows() tournament must still prove: everyone knows me, I know nobody."

## ⚠️ Pitfalls
- The elimination phase finds a *candidate*, not guaranteed celebrity — always verify.
- Verification must check both directions: all others know candidate (n-1 checks), AND candidate knows nobody (n-1 checks).
- If the candidate fails verification, return -1 — there is no celebrity.
- Don't skip the verification step even if the candidate seems obvious.

## ✍️ Your turn
1. `int candidate = 0;`
2. Loop `i` from 1 to n-1: if `knows(candidate, i)` → `candidate = i`.
3. Verify: loop all `j` from 0 to n-1 (skip j == candidate):
   - if `knows(candidate, j)` → return -1.
   - if `!knows(j, candidate)` → return -1.
4. Return `candidate`.
5. Dry-run with a 4×4 knows matrix where person 2 is the celebrity, in your notebook.
