# Last Stone Weight
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `HeapPriorityQueue` · **ID:** Q018
> **Companies:** Amazon
> **LeetCode:** [last-stone-weight](https://leetcode.com/problems/last-stone-weight/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You have a collection of stones with positive integer weights. Each turn, pick the **two heaviest** stones and smash them. If equal weight, both are destroyed. If different, the smaller is destroyed and the larger is reduced by the smaller's weight. Return the weight of the last stone, or 0 if none remain.

## 🧠 Intuition & Visualization
We always need the **two maximum elements**. That's exactly what a **Max-Heap (Priority Queue)** provides in O(log n) per operation.

**Example:** `stones = [2,7,4,1,8,1]`

| Turn | Heap (sorted desc) | Pick two | Result | Action |
|------|--------------------|----------|--------|--------|
| 1    | [8,7,4,2,1,1]     | 8, 7     | 8-7=1  | push 1 |
| 2    | [4,2,1,1,1]       | 4, 2     | 4-2=2  | push 2 |
| 3    | [2,1,1,1]         | 2, 1     | 2-1=1  | push 1 |
| 4    | [1,1,1]           | 1, 1     | 0      | both destroyed |
| 5    | [1]               | only one | —      | stop |

Return 1.

## 🐌 Brute Force
Each turn, scan the array twice to find the two maxima, remove them, conditionally add remainder.
- **Time:** O(n²) — n turns, each O(n) scan  
- **Space:** O(1)

## ⚡ Optimal
**Max-Heap:**
1. Add all stones to a max-heap (in Java: negate values for `PriorityQueue` which is min-heap)
2. While heap size > 1: poll two max values `y` and `x` (y ≥ x), if y != x push `y - x`
3. Return heap is empty ? 0 : heap.peek()

- **Time:** O(n log n) — each of n turns does O(log n) heap ops  
- **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"We repeatedly need the two heaviest stones — a max-heap gives us both in O(log n). I load all stones into a max-heap, then each turn I poll the two largest: if equal they cancel, if different I push their difference back. I continue until one or zero stones remain. Time is O(n log n) for n stones with log n heap operations each. Space is O(n). Edge cases: single stone returns its weight directly, two equal stones returns 0, all same weight eventually returns 0."

## 🔑 Pattern & Mnemonic
**Max-Heap for repeated maximum extraction** — whenever a problem says "pick the two largest/smallest repeatedly", reach for a heap.

Mnemonic: *"Always smash the two biggest. Heap keeps order for free."*

## ⚠️ Pitfalls
- Java's `PriorityQueue` is a min-heap by default — negate values or pass `Collections.reverseOrder()`
- Not handling the case where heap becomes empty (both stones equal) — return 0, not peek()
- Smashing same-weight stones: both are removed, push nothing (difference = 0 means no stone)
- Using `poll` without checking heap size > 1 can throw NoSuchElementException

## ✍️ Your turn
1. Create `PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder())`
2. Add all stones to the heap
3. While `maxHeap.size() > 1`: `y = poll(), x = poll()`, if `y != x` push `y - x`
4. Return `maxHeap.isEmpty() ? 0 : maxHeap.peek()`
5. Dry-run `[2,7,4,1,8,1]` in your notebook — draw the heap state after each smash
