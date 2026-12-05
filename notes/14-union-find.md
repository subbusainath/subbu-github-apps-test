# 14. Union-Find (Disjoint Set Union)

## The idea in one line
Keep track of which items are in the same group, supporting "merge two groups" and "are these two in the same group?" in nearly O(1) each.

## How it works
Each item points to a parent; the root of a tree is the group's representative.
- `find(x)`: follow parents up to the root. **Path compression**: point every node you pass directly at the root, so the next find is instant.
- `union(a, b)`: find both roots; if different, attach the smaller tree under the larger (**union by size/rank**) and return True. If the same, they were already connected (in a graph, this edge makes a **cycle**).

```
union(1,2): 1-2         parent: 2->1
union(3,4): 3-4         parent: 4->3
union(2,4): roots 1 and 3 -> attach 3 under 1
find(4): 4 -> 3 -> 1, compress: 4 -> 1
```
With both optimisations, each operation is O(alpha(n)), where alpha is the inverse Ackermann function: at most 4 for any real input. Say "effectively constant".

## Recognise it
- "Number of connected components", "number of provinces", given as **edges** or pairs
- "Is the graph a valid tree?" / "find the redundant edge" (cycle in an **undirected** graph)
- Edges arrive one at a time, and you must answer connectivity after each (dynamic connectivity)
- "Accounts merge", "similar strings groups", "equations a == b, b != c, satisfiable?"
- **Kruskal's minimum spanning tree**: sort edges by weight, union if not connected

## Blueprint
1. Map items to integer ids 0..n-1 (use a dict if items are strings/emails).
2. Initialise `parent[i] = i`, `size[i] = 1`, `components = n`.
3. For each relation, `union(a, b)`; when it returns True, `components -= 1`.
4. If a union returns False, the two were already connected: that edge is redundant (a cycle).
5. Answer the question: components, the redundant edge, or groups (bucket items by `find(i)`).

## Code template
```python
class DSU:
    def __init__(self, n):
        self.parent = list(range(n))
        self.size = [1] * n
        self.components = n

    def find(self, x):
        while self.parent[x] != x:
            self.parent[x] = self.parent[self.parent[x]]   # path halving
            x = self.parent[x]
        return x

    def union(self, a, b):
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return False                    # already connected: cycle
        if self.size[ra] < self.size[rb]:
            ra, rb = rb, ra
        self.parent[rb] = ra
        self.size[ra] += self.size[rb]
        self.components -= 1
        return True

# Valid tree: exactly n - 1 edges and no cycle
def valid_tree(n, edges):
    if len(edges) != n - 1:
        return False
    dsu = DSU(n)
    return all(dsu.union(a, b) for a, b in edges)

# Kruskal MST
def mst_cost(n, edges):                      # edges: (w, u, v)
    dsu, total = DSU(n), 0
    for w, u, v in sorted(edges):
        if dsu.union(u, v):
            total += w
    return total if dsu.components == 1 else -1
```

## Variations
- **Grid DSU**: cell `(r, c)` -> id `r * cols + c`. Number of Islands II (cells added over time).
- **DSU with weights**: Evaluate Division (store ratio to parent).
- **Offline queries**: sort queries and edges by a threshold, union edges as the threshold grows.
- **Accounts Merge**: union emails within an account; group by root.
- Alternative for static graphs: BFS/DFS counts components equally well. DSU shines when edges arrive over time.

## Complexity, the easy way
- Each `find`/`union`: **O(alpha(n))**, treat as **O(1)**.
- m operations on n items: **O(n + m * alpha(n))**, so effectively O(n + m).
- Without path compression and union by size: O(n) per find in the worst case (a chain).
- Kruskal: dominated by the sort, **O(E log E)**.
- Space: **O(n)**.

## Edge cases and pitfalls
- Forgetting `find` on both sides before comparing (compare roots, not items).
- Not mapping string ids to integers consistently.
- Recursive `find` hits the recursion limit on long chains in Python: use the iterative version above.
- Valid tree also needs exactly n - 1 edges (otherwise disconnected or cyclic).

## Problems to practise
| Difficulty | Problem |
|---|---|
| Medium | 547 Number of Provinces, 323 Number of Connected Components, 261 Graph Valid Tree, 684 Redundant Connection, 721 Accounts Merge, 990 Satisfiability of Equality Equations, 1584 Min Cost to Connect All Points, 399 Evaluate Division, 1319 Number of Operations to Make Network Connected |
| Hard | 305 Number of Islands II, 128 Longest Consecutive Sequence (DSU version), 685 Redundant Connection II, 1579 Remove Max Number of Edges to Keep Graph Fully Traversable |

## What to say in the interview
- "Edges come in one at a time and I only need to know connectivity, so Union-Find fits: each union and find is effectively O(1) with path compression and union by size."
- "If a union finds both endpoints already in one set, that edge closes a cycle."

## Where it goes in this repo
Topic folder: `graphs` (e.g. `graphs/union_find`). Write the DSU once per language and reuse it.
