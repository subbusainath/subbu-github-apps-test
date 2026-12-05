# 08. Trees: DFS and BFS

## The idea in one line
Almost every tree problem is "do something at this node using the answers from the left and right subtrees" (DFS), or "process the tree level by level" (BFS).

## How it works
**DFS (recursion).** Trust the recursion: assume `solve(node.left)` and `solve(node.right)` return correct answers, then combine them at the current node. The only things to design are the **base case** (usually `node is None`) and the **combine step**.

Max depth:
```
depth(None) = 0
depth(node) = 1 + max(depth(left), depth(right))
```

Two directions of information flow:
- **Bottom-up (return values)**: children report up (height, is-balanced, max path sum).
- **Top-down (parameters)**: parent passes down (current path sum, allowed min/max for BST validation, depth).

**BFS (queue).** Use a queue; process one level at a time by reading `len(queue)` at the start of each level. Use it for anything about levels, the right side view, or the shortest distance in an unweighted tree.

**Traversal orders.** Preorder (node, left, right): copy/serialise. Inorder (left, node, right): **sorted order for a BST**. Postorder (left, right, node): when you need children's answers first (delete, heights).

## Recognise it
- Input is a `TreeNode`; "depth", "height", "diameter", "balanced", "same tree", "subtree"
- "Path sum", "lowest common ancestor", "serialise"
- "Level order", "zigzag", "right side view", "minimum depth": BFS
- **BST**: "kth smallest", "validate", "search/insert", "closest value": use the ordering (inorder = sorted; go left or right, not both)
- "Construct a tree from preorder and inorder"

## Blueprint
1. Decide: answer depends on subtrees (DFS bottom-up), on the path from the root (DFS top-down), or on levels (BFS)?
2. Write the function signature: what does it **return** for one subtree? What does it need **passed in**?
3. Base case: `None` returns the neutral value (0, True, None, -inf).
4. Combine: compute the node's answer from the children's answers.
5. If the global answer differs from what you return (diameter, max path sum), keep a separate `best` variable and update it at each node.
6. Test on: empty tree, single node, a skewed tree (linked-list shape), a full tree.

## Code template
```python
from collections import deque
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val, self.left, self.right = val, left, right

# Bottom-up DFS with a global answer: diameter
def diameter(root):
    best = 0
    def height(node):
        nonlocal best
        if not node:
            return 0
        l, r = height(node.left), height(node.right)
        best = max(best, l + r)        # path through this node
        return 1 + max(l, r)           # what the parent needs
    height(root)
    return best

# Top-down DFS: validate BST with bounds
def is_valid_bst(node, lo=float('-inf'), hi=float('inf')):
    if not node:
        return True
    if not (lo < node.val < hi):
        return False
    return is_valid_bst(node.left, lo, node.val) and is_valid_bst(node.right, node.val, hi)

# BFS level order
def level_order(root):
    if not root:
        return []
    res, q = [], deque([root])
    while q:
        level = []
        for _ in range(len(q)):        # exactly this level
            node = q.popleft()
            level.append(node.val)
            if node.left: q.append(node.left)
            if node.right: q.append(node.right)
        res.append(level)
    return res

# Iterative inorder (for kth smallest in BST)
def kth_smallest(root, k):
    stack, node = [], root
    while stack or node:
        while node:
            stack.append(node); node = node.left
        node = stack.pop()
        k -= 1
        if k == 0:
            return node.val
        node = node.right

# Lowest common ancestor (binary tree)
def lca(root, p, q):
    if not root or root is p or root is q:
        return root
    l, r = lca(root.left, p, q), lca(root.right, p, q)
    return root if l and r else l or r
```

## Variations
- **Max path sum**: return the best single-branch gain `max(0, ...)`; update global with `node + left + right`.
- **LCA in a BST**: walk from the root; split point where p and q go different ways.
- **Serialize/deserialize**: preorder with `#` for None.
- **Build from preorder + inorder**: root is `preorder[0]`; its index in inorder splits left/right (use a value -> index map).
- **Path Sum III**: prefix sums on the root-to-node path ([04](04-prefix-sums.md)).
- **Morris traversal**: O(1) space inorder (rarely needed, good to mention).

## Complexity, the easy way
- Each node is visited once: **O(n)** time.
- DFS space = **O(h)** recursion depth: O(log n) if balanced, **O(n) if skewed**.
- BFS space = **O(w)**, the widest level: up to n/2 in a full tree.
- BST search/insert: O(h). Balanced O(log n), worst O(n).

## Edge cases and pitfalls
- Validating a BST by only comparing with direct children is wrong: use bounds.
- Duplicates in BSTs: ask whether they go left, right, or aren't allowed.
- Python recursion limit on deep (skewed) trees: mention iterative versions.
- Using `if node.val` when the value can be 0: check `if node` instead.
- Rust: trees are `Option<Rc<RefCell<TreeNode>>>` on LeetCode. Practise `.borrow()` and `.clone()` on these.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 104 Maximum Depth, 226 Invert Binary Tree, 100 Same Tree, 572 Subtree of Another Tree, 543 Diameter, 110 Balanced Binary Tree, 112 Path Sum, 235 LCA of a BST |
| Medium | 102 Level Order Traversal, 199 Right Side View, 98 Validate BST, 230 Kth Smallest in a BST, 105 Construct from Preorder and Inorder, 236 LCA of a Binary Tree, 1448 Count Good Nodes, 437 Path Sum III, 103 Zigzag Level Order |
| Hard | 124 Binary Tree Maximum Path Sum, 297 Serialize and Deserialize Binary Tree |

## What to say in the interview
- "Each call returns the height of its subtree; the diameter through a node is left height + right height. I keep the best in a variable. O(n) time, O(h) space."
- State h explicitly: "O(log n) if balanced, O(n) worst case for a skewed tree."

## Where it goes in this repo
Topic folder: `trees`. Put a shared `TreeNode` (and a helper to build a tree from a level-order list like `[3, 9, 20, None, None, 15, 7]`) in each language for tests.
