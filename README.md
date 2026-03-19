# Binary Tree Missions

A set of 5 binary tree problems I solved, each focusing on a different concept.

---

## Mission 1 — Build Tree from Level Order Array

Build a binary tree from an array (level by level), skipping `-1` values, then print each level separately.

**Key idea:** Use a Queue to assign children level by level, and skip any `-1` as a null node.

---

## Mission 2 — Check if a Tree is a Valid BST

Verify whether a binary tree satisfies BST rules (left < root < right) at every node.

**Key idea:** Run an Inorder traversal — in a valid BST, values must always be strictly increasing.

---

## Mission 3 — Range Sum in BST

Given a range [L, R], calculate the sum of all node values that fall within that range.

**Key idea:** Use BST properties to skip entire subtrees — if the current node is smaller than L, only go right; if larger than R, only go left.

---

## Mission 4 — Lowest Common Ancestor (LCA)

Find the lowest node in the BST that is an ancestor of both nodes p and q.

**Key idea:** If both values are smaller → go left. If both are larger → go right. Otherwise, the current node is the LCA.

---

## Mission 5 — Reconstruct Tree from Preorder + Inorder

Given a preorder and inorder traversal array, rebuild the original binary tree and print its postorder traversal.

**Key idea:** The first element of preorder is always the root. Find it in inorder to split the tree into left and right subtrees, then recurse.
