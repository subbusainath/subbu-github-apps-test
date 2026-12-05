# 12. Graphs: BFS and DFS

## The idea in one line
Model the problem as nodes and edges, then explore with DFS (go deep, good for connectivity and components) or BFS (go level by level, gives the **shortest path in an unweighted graph**), always with a **visited** set.

## How it works
**Representations.**
- Adjacency list: `graph[u] = [v1, v2, ...]`, built from an edge list. The default.
- Grid: each cell is a node; neighbours are the 4 (or 8) adjacent cells. No need to build a graph.
- Implicit: nodes are states (a word, a lock combination); edges are valid moves.

**DFS** follows one path until stuck, then backs up. Recursive or with a stack.
**BFS** uses a queue; nodes are discovered in order of distance from the start. The first time you reach the target, you've found the shortest path (in number of edges).

```
Grid, count islands:
1 1 0
0 1 0      start DFS at each unvisited '1', flood-fill it,
0 0 1      count how many times you started -> 2 islands
```

**Multi-source BFS**: put **all** starting points in the queue at distance 0. Rotting Oranges, Walls and Gates, 01 Matrix.

## Recognise it
- Grid of cells with "connected", "islands", "regions", "flood fill"
- "Shortest path / minimum steps / fewest moves" with **equal** edge costs: BFS
- Relationships: friends, flights, prerequisites, "can you reach X from Y"
- "Clone a graph", "is it a tree", "is it bipartite"
- Transform-one-word-to-another, lock combinations: implicit graph + BFS
- Weighted edges: [15-shortest-paths.md](15-shortest-paths.md); dependencies/order: [13-topological-sort.md](13-topological-sort.md); dynamic merging: [14-union-find.md](14-union-find.md)

## Blueprint
1. Identify nodes and edges. Directed or undirected? Weighted? Can it have cycles?
2. Build the adjacency list (or use the grid directly).
3. Pick DFS (components, any path, cycle detection) or BFS (shortest path, levels, spreading).
4. Mark nodes **visited when you push them** (BFS) or on entry (DFS). Not when you pop: that causes duplicates.
5. Loop over all nodes as starting points if the graph might be disconnected.
6. Track extra state as needed: distance, parent, colour, component id.

## Code template
```python
from collections import deque, defaultdict

DIRS = ((1, 0), (-1, 0), (0, 1), (0, -1))

# Grid DFS: number of islands
def num_islands(grid):
    m, n = len(grid), len(grid[0])
    def dfs(r, c):
        if not (0 <= r < m and 0 <= c < n) or grid[r][c] != '1':
            return
        grid[r][c] = '0'                     # mark visited in place
        for dr, dc in DIRS:
            dfs(r + dr, c + dc)
    count = 0
    for r in range(m):
        for c in range(n):
            if grid[r][c] == '1':
                dfs(r, c); count += 1
    return count

# BFS shortest path in an unweighted graph
def shortest_path(n, edges, src, dst):
    graph = defaultdict(list)
    for u, v in edges:
        graph[u].append(v); graph[v].append(u)
    dist = {src: 0}
    q = deque([src])
    while q:
        u = q.popleft()
        if u == dst:
            return dist[u]
        for v in graph[u]:
            if v not in dist:                # visited on push
                dist[v] = dist[u] + 1
                q.append(v)
    return -1

# Multi-source BFS: rotting oranges (minutes until all rotten)
def oranges_rotting(grid):
    m, n = len(grid), len(grid[0])
    q = deque((r, c) for r in range(m) for c in range(n) if grid[r][c] == 2)
    fresh = sum(row.count(1) for row in grid)
    minutes = 0
    while q and fresh:
        for _ in range(len(q)):
            r, c = q.popleft()
            for dr, dc in DIRS:
                nr, nc = r + dr, c + dc
                if 0 <= nr < m and 0 <= nc < n and grid[nr][nc] == 1:
                    grid[nr][nc] = 2; fresh -= 1; q.append((nr, nc))
        minutes += 1
    return minutes if fresh == 0 else -1

# Cycle detection in a DIRECTED graph: 3 colours
def has_cycle(n, graph):
    WHITE, GRAY, BLACK = 0, 1, 2
    color = [WHITE] * n
    def dfs(u):
        color[u] = GRAY                      # on the current path
        for v in graph[u]:
            if color[v] == GRAY or (color[v] == WHITE and dfs(v)):
                return True
        color[u] = BLACK                     # fully done
        return False
    return any(color[u] == WHITE and dfs(u) for u in range(n))
```

## Variations
- **Bipartite check**: BFS/DFS colouring with 2 colours; conflict means not bipartite.
- **Clone graph**: DFS with a map old -> new.
- **Reverse thinking**: Pacific Atlantic Water Flow and Surrounded Regions start from the borders, not from each cell.
- **Undirected cycle**: DFS ignoring the parent edge, or Union-Find.
- **Word Ladder**: BFS over words; neighbours via wildcard patterns (`h*t`).
- **0-1 BFS**: edges of weight 0 or 1, use a deque (push 0-weight to the front).
- **Bidirectional BFS**: search from both ends; meet in the middle (good follow-up for Word Ladder).

## Complexity, the easy way
- Every node is visited once and every edge is checked once (twice if undirected): **O(V + E)**.
- Grid of m x n: V = m*n, E is about 4*m*n, so **O(m * n)**.
- Space: visited + queue/stack: **O(V)**. Recursive DFS depth can reach O(V) (a snake-shaped grid), which can overflow the stack in Python/Java for big grids.

## Edge cases and pitfalls
- Marking visited when popping in BFS (nodes enqueued many times; can be exponential).
- Forgetting disconnected components (loop over all nodes).
- Modifying the input grid: ask if that's allowed, or use a visited set.
- Bounds checks before reading `grid[r][c]`.
- Directed vs undirected: add the edge both ways for undirected.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 733 Flood Fill, 463 Island Perimeter, 1971 Find if Path Exists in Graph |
| Medium | 200 Number of Islands, 695 Max Area of Island, 133 Clone Graph, 994 Rotting Oranges, 417 Pacific Atlantic Water Flow, 130 Surrounded Regions, 286 Walls and Gates, 785 Is Graph Bipartite?, 1091 Shortest Path in Binary Matrix, 542 01 Matrix, 752 Open the Lock |
| Hard | 127 Word Ladder, 1293 Shortest Path in a Grid with Obstacles Elimination, 329 Longest Increasing Path in a Matrix (DFS + memo) |

## What to say in the interview
- "All edges have equal weight, so BFS finds the shortest path: the first time I reach a node is via the fewest edges."
- "Each cell is visited once, so it's O(m * n) time and space."
- For deep grids, offer the iterative version to avoid stack overflow.

## Where it goes in this repo
Topic folder: `graphs`.
