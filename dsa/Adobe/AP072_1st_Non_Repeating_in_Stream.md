# AP072 — 1st Non Repeating in Stream

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings / Queue`
> **Companies:** Adobe, Amazon, Apple, GoldmanSachs, Google, Meta, Microsoft, Tcs, Walmartlabs
> **LeetCode:** [first-unique-character-in-a-string](https://leetcode.com/problems/first-unique-character-in-a-string/) (streaming variant)
> **Status:** ✅ DONE · **Last solved:** 5/2/26 · **Revision 1:** PENDING

For each prefix of a character stream, report the **first non-repeating** character
so far (or `#` if none). Output one char per step.

---

## 🧠 The Visualization — "Bank Line Hero" (stream = `aabc`)

A queue is the physical line; a `freq[26]` is the manager's notebook. Each new char
joins the back; anyone at the **front** whose count rose above 1 is kicked out forever.
The survivor at the front is the answer.

| Step | Char | Queue (front→back) | freq | Front (hero) | Output |
|------|------|--------------------|------|--------------|--------|
| 1 | `a` | `[a]`     | a:1        | `a`     | `a`  |
| 2 | `a` | `[]`      | a:2        | cleaned | `#`  |
| 3 | `b` | `[b]`     | a:2,b:1    | `b`     | `b`  |
| 4 | `c` | `[b,c]`   | a:2,b:1,c:1| `b`     | `b`  |

Result: `a#bb`

---

## 🐌 Approach 1 — Brute Force (re-scan each prefix)

For every position `i`, recount frequencies in `A[0..i]` and take the first char with
count 1. Correct but quadratic.

- **Time:** `O(n²)` · **Space:** `O(1)` (26-int table per step)

```java
public static String solveBrute(String A) {
    StringBuilder res = new StringBuilder();
    for (int i = 0; i < A.length(); i++) {
        int[] freq = new int[26];
        for (int j = 0; j <= i; j++) freq[A.charAt(j) - 'a']++;
        char ans = '#';
        for (int j = 0; j <= i; j++)
            if (freq[A.charAt(j) - 'a'] == 1) { ans = A.charAt(j); break; }
        res.append(ans);
    }
    return res.toString();
}
```

---

## ⚡ Approach 2 — Optimal (Queue + freq, clean the front)

Push each char and bump its freq; evict from the **front** while the front char's
freq > 1. Each char enters/leaves the queue at most once.

- **Time:** `O(n)` · **Space:** `O(1)` (queue ≤ 26 distinct + freq[26])

```java
public static String solve(String A) {
    int[] freq = new int[26];
    Queue<Character> q = new LinkedList<>();
    StringBuilder res = new StringBuilder();
    for (int i = 0; i < A.length(); i++) {
        char ch = A.charAt(i);
        freq[ch - 'a']++;
        q.add(ch);
        while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) q.remove();
        res.append(q.isEmpty() ? '#' : q.peek());
    }
    return res.toString();
}
```

## 🗒️ Notes
- Mnemonic: **Bank Line Analogy (Queue + Freq Array)** — line keeps order, notebook keeps counts.
- Pitfall: clean the front with a **while**, not an `if` — several front chars can be stale at once.
- Only lowercase a–z assumed → `freq[26]`. For full ASCII use `int[128]`; for Unicode use a `HashMap`.
