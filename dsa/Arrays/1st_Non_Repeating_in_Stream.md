# AP072 — 1st Non Repeating in Stream

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings / Queue`
> **Companies:** Adobe, Amazon, Apple, GoldmanSachs, Google, Meta, Microsoft, Tcs, Walmartlabs
> **LeetCode:** [first-unique-character-in-a-string](https://leetcode.com/problems/first-unique-character-in-a-string/) (streaming variant)
> **Status:** ✅ DONE · **Last solved:** 5/2/26 · **Revision 1:** PENDING

For each prefix of a character stream, report the **first non-repeating** character
so far (or `#` if none). Output one char per step.

---

## 🧠 Visualization — "Bank Line Hero" (stream = `aabc`)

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

## 🐌 Brute Force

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

## ⚡ Optimal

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

---

## 🎤 How to Explain to the Interviewer

"The problem asks me to, after each character arrives in a stream, report the first character seen so far that hasn't repeated yet — or `#` if none exists.

The brute baseline is to rescan the prefix every step: recount frequencies from index 0 to i, then walk left-to-right picking the first char with count exactly 1. That's O(n²) overall and doesn't scale.

The key insight is that order matters — I need the *earliest* arriving unique char, so a Queue is the right structure to preserve arrival order. I pair it with a `freq[26]` array to track how many times each char has appeared.

On each new character: I bump its frequency, push it to the back of the queue, then clean the front — using a `while` loop, not an `if` — evicting any front character whose frequency has gone above 1. The surviving front is my answer.

Time is O(n) because each character is enqueued and dequeued at most once. Space is O(1) since the queue holds at most 26 distinct lowercase letters and the freq array is fixed size.

Edge cases: a stream of all identical chars produces all `#`s; a single-char stream always returns that char."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Queue + Frequency Array — "maintain ordered candidates, evict stale ones from the front."

**Mnemonic:** *Bank Line with a Notebook* — the queue is the waiting line (order preserved), the freq array is the manager's notebook (tracks repeat visits). Anyone who visited more than once gets kicked from the front.

---

## ⚠️ Pitfalls

- Use a **`while`** loop to clean the front, not an `if` — multiple stale chars can pile up at the front simultaneously.
- Only lowercase a–z assumed → `freq[26]`. For full ASCII use `int[128]`; for Unicode use a `HashMap`.

---

## 🗒️ Notes

- Mnemonic: **Bank Line Analogy (Queue + Freq Array)** — line keeps order, notebook keeps counts.
- Pitfall: clean the front with a **while**, not an `if` — several front chars can be stale at once.
- Only lowercase a–z assumed → `freq[26]`. For full ASCII use `int[128]`; for Unicode use a `HashMap`.
