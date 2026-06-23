# Delete a Node LL
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** Q034
> **Companies:** Microsoft
> **LeetCode:** [delete-node-in-a-linked-list](https://leetcode.com/problems/delete-node-in-a-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are given access to a node in a singly linked list (not the head). Delete that node. You do NOT have access to the head of the list. The node is guaranteed not to be the tail. (This is LeetCode 237 — Delete Node in a Linked List.)

## 🧠 Intuition & Visualization
You can't traverse backward to find the previous node without the head. The trick: instead of deleting the node itself, copy the next node's value into the current node, then skip the next node.

Example: List `1 → 2 → 3 → 4`, delete node with value `3` (given direct access to that node):

| Step | Action | List state |
|------|--------|------------|
| Start | node points to `3` | 1 → 2 → **3** → 4 |
| Copy | node.val = node.next.val | 1 → 2 → **4** → 4 |
| Skip | node.next = node.next.next | 1 → 2 → **4** → null |

Result: `1 → 2 → 4` — effectively deleted `3`.

## 🐌 Brute Force
Without head access, the standard "find previous node and relink" approach is impossible. The copy trick is the only viable O(1) solution for this problem variant.

## ⚡ Optimal
Copy next node's data into current node and remove the next node.
- **Time:** O(1)
- **Space:** O(1)

Steps:
1. `node.val = node.next.val`
2. `node.next = node.next.next`

## 🎤 How to Explain to the Interviewer
"This is a trick question — we're given the node to delete but not the head. Normally deletion requires updating the previous node's pointer, which needs traversal from head. But since we can't do that, we use a clever trick: overwrite the current node's value with its next node's value, then skip over the next node by updating the next pointer. This effectively makes the current node 'become' its next node, and the old next node gets garbage collected. It's O(1) time and space. The constraint is the node must not be the tail — if it were, we'd have no next node to copy from."

## 🔑 Pattern & Mnemonic
**Copy-forward-delete: disguise current node as its successor**
Mnemonic: "Can't delete yourself? Become your next self."

## ⚠️ Pitfalls
- The given node must not be the tail — copying from null would crash.
- This approach changes the actual node object's value, which could matter if external references point to the original node expecting original data.
- Don't confuse this with BST node deletion (LeetCode 450) which is a different and more complex problem.

## ✍️ Your turn
1. Assign `node.val = node.next.val`.
2. Assign `node.next = node.next.next`.
3. That's it — verify on the example `[4,5,1,9]` deleting node `5` → expected `[4,1,9]`.
4. Think: why does this NOT work if the node to delete is the last node?
5. Write in your notebook what "deletion" really means here — value overwrite + pointer skip.
