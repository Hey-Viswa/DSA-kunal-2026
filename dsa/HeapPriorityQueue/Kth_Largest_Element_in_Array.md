# Kth Largest Element in Array
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `HeapPriorityQueue` · **ID:** Q021
> **Companies:** Amazon
> **LeetCode:** [kth-largest-element-in-an-array](https://leetcode.com/problems/kth-largest-element-in-an-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums` and an integer `k`, return the **kth largest** element in the array. Note this is the kth largest in sorted order, not the kth distinct element. You must solve it without fully sorting the array (aim for better than O(n log n) average).

## 🧠 Intuition & Visualization
**Min-Heap of size k:** Maintain a min-heap of the k largest elements seen so far. The heap's minimum (top) is the kth largest.

**Example:** `nums=[3,2,1,5,6,4], k=2`

| Element | Heap (min at top) | Action |
|---------|------------------|--------|
| 3       | [3]              | add |
| 2       | [2,3]            | add |
| 1       | [2,3]            | 1 < heap.min(2), skip |
| 5       | [3,5]            | 5 > heap.min(2), pop 2, push 5 |
| 6       | [5,6]            | 6 > heap.min(3), pop 3, push 6 |
| 4       | [5,6]            | 4 < heap.min(5), skip |

Heap top = 5 → answer is 5 (2nd largest).

## 🐌 Brute Force
Sort the array descending, return `nums[k-1]`.
- **Time:** O(n log n)  
- **Space:** O(1) in-place sort

## ⚡ Optimal Option 1
**Min-Heap of size k:**
1. Add elements one by one to a min-heap
2. If heap size > k, remove the minimum
3. After all elements, `heap.peek()` = kth largest

- **Time:** O(n log k)  
- **Space:** O(k)

## ⚡ Optimal Option 2
**QuickSelect (Lomuto/Hoare partition):**
- Average O(n), Worst O(n²) — partition array around a pivot; if pivot lands at `n-k`, that's the answer; recurse on the appropriate half.

- **Time:** O(n) average, O(n²) worst  
- **Space:** O(1) / O(log n) recursion

QuickSelect is faster on average but has worst-case risk. Heap is safer for interviews.

## 🎤 How to Explain to the Interviewer
"We want the kth largest without fully sorting. One approach is a min-heap of size k: I stream elements in, keeping only the k largest — if the heap exceeds k, I remove the minimum. At the end, the heap's root is the kth largest. This runs in O(n log k) time and O(k) space, better than O(n log n) sort when k is small. I can also use QuickSelect which gives O(n) average — I partition around a random pivot; if the pivot's sorted position is n-k, that's the answer; otherwise recurse on one side. I'd use QuickSelect if asked for O(n) average time, and the heap approach as a reliable O(n log k) solution."

## 🔑 Pattern & Mnemonic
**Min-Heap for Kth Largest** — counterintuitively, use a MIN-heap to find the K-th LARGEST.

Mnemonic: *"To find kth largest, keep a min-heap of size k. The smallest of the top-k is your answer."*

## ⚠️ Pitfalls
- Using a max-heap of all elements costs O(k log n) for k polls — heap of size k is better
- Off-by-one: kth largest in a sorted-descending array is at index k-1 (0-indexed)
- QuickSelect: choosing bad pivots (always min/max) degrades to O(n²) — use random pivot
- Duplicates are fine — "kth largest" counts with repetition

## ✍️ Your turn
1. Create `PriorityQueue<Integer> minHeap = new PriorityQueue<>()`
2. For each num: add to heap; if `heap.size() > k`, poll (removes smallest)
3. Return `minHeap.peek()`
4. Optionally, implement QuickSelect: partition around pivot, check pivot index vs (n-k), recurse
5. Dry-run `[3,2,3,1,2,4,5,5,6], k=4` in your notebook — trace the heap after each element
