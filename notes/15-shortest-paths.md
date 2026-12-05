# 15. Shortest paths: Dijkstra and friends

## The idea in one line
With non-negative edge weights, always expand the closest unfinished node next (a min-heap does this): the first time a node is popped, its distance is final. That's Dijkstra.

## How it works
1. `dist[src] = 0`, everything else infinity. Push `(0, src)` on a min-heap.
2. Pop the smallest `(d, u)`. If `d > dist[u]`, it's a stale entry: skip it.
3. For each edge `u -> v` with weight w: if `d + w < dist[v]`, update `dist[v]` and push `(dist[v], v)` (this is called **relaxing** the edge).
4. Repeat until the heap is empty (or until you pop the target).

Why it works: weights are non-negative, so once the smallest tentative distance is popped, no other path can reach that node more cheaply later.

**Which algorithm when:**
| Graph | Use | Time |
|---|---|---|
| Unweighted (all weights equal) | BFS ([12](12-graphs.md)) | O(V + E) |
| Weights only 0 or 1 | 0-1 BFS with a deque | O(V + E) |
| Non-negative weights | **Dijkstra** | O((V + E) log V) |
| Negative weights, or "at most k edges" | Bellman-Ford | O(V * E) or O(k * E) |
| All pairs, small V (<= ~400) | Floyd-Warshall | O(V^3) |
| DAG | DP in topological order ([13](13-topological-sort.md)) | O(V + E) |
| Connect everything at minimum total cost | Not a shortest path: MST (Prim or Kruskal, [14](14-union-find.md)) | O(E log V) |

## Recognise it
- "Minimum cost / time / effort to get from A to B" with **different** edge weights
- "Network delay time", "cheapest flights", "path with minimum effort / maximum probability"
- Grid where moving into a cell has a cost
- "Within k stops" (Bellman-Ford with k rounds, or Dijkstra with state `(node, stops)`)

## Blueprint
1. Confirm weights are non-negative (otherwise Bellman-Ford).
2. Build an adjacency list of `(neighbour, weight)`.
3. Decide the **state**: usually just the node, but extend it if the problem has extra constraints (`(node, stops_used)`, `(cell, keys_held)`).
4. Run Dijkstra with the stale-entry check.
5. Read the answer: `dist[target]`, `max(dist)` (network delay), or return as soon as the target is popped.
6. For "maximise the minimum / minimise the maximum along the path" (Path With Minimum Effort), replace `d + w` with `max(d, w)`; Dijkstra still works.

## Code template
```python
import heapq
from collections import defaultdict

def dijkstra(n, edges, src):            # edges: (u, v, w), directed
    graph = defaultdict(list)
    for u, v, w in edges:
        graph[u].append((v, w))
    dist = [float('inf')] * n
    dist[src] = 0
    heap = [(0, src)]
    while heap:
        d, u = heapq.heappop(heap)
        if d > dist[u]:
            continue                     # stale entry
        for v, w in graph[u]:
            nd = d + w
            if nd < dist[v]:
                dist[v] = nd
                heapq.heappush(heap, (nd, v))
    return dist

# Bellman-Ford limited to k edges (Cheapest Flights Within K Stops: k+1 edges)
def bellman_ford_k(n, edges, src, dst, k_edges):
    dist = [float('inf')] * n
    dist[src] = 0
    for _ in range(k_edges):
        new = dist[:]                    # copy: use last round's values only
        for u, v, w in edges:
            if dist[u] + w < new[v]:
                new[v] = dist[u] + w
        dist = new
    return dist[dst] if dist[dst] < float('inf') else -1

# Floyd-Warshall (all pairs)
def floyd(n, edges):
    d = [[float('inf')] * n for _ in range(n)]
    for i in range(n): d[i][i] = 0
    for u, v, w in edges: d[u][v] = min(d[u][v], w)
    for k in range(n):
        for i in range(n):
            for j in range(n):
                if d[i][k] + d[k][j] < d[i][j]:
                    d[i][j] = d[i][k] + d[k][j]
    return d
```

## Variations
- **Prim's MST**: like Dijkstra, but the heap key is the edge weight alone, not the total distance.
- **Path reconstruction**: store `parent[v] = u` on each improvement; walk back from the target.
- **Maximum probability path**: max-heap of probabilities, multiply instead of add.
- **Swim in Rising Water / Minimum Effort**: bottleneck paths, `max` instead of `+` (binary search + BFS also works).

## Complexity, the easy way
- Dijkstra with a binary heap: each edge can push once, each push/pop is O(log E) = O(log V): **O((V + E) log V)**. Space O(V + E).
- Bellman-Ford: V - 1 (or k) rounds x E edges: **O(V * E)**.
- Floyd-Warshall: three nested loops over V: **O(V^3)** time, O(V^2) space.

## Edge cases and pitfalls
- Negative edge weights: Dijkstra gives wrong answers. Use Bellman-Ford (which also detects negative cycles with one extra round).
- Missing the stale-entry check: still correct but slower.
- Unreachable nodes stay at infinity: return -1 as the problem asks.
- In Bellman-Ford with a stop limit, updating `dist` in place lets a path use more edges than allowed in one round: copy first.
- Overflow: Java `Integer.MAX_VALUE + w` wraps negative. Use `long` or check for infinity first.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Medium | 743 Network Delay Time, 787 Cheapest Flights Within K Stops, 1631 Path With Minimum Effort, 1514 Path with Maximum Probability, 1584 Min Cost to Connect All Points (MST), 1334 Find the City With the Smallest Number of Neighbors (Floyd) |
| Hard | 778 Swim in Rising Water, 332 Reconstruct Itinerary (Eulerian path, related), 882 Reachable Nodes in Subdivided Graph, 1368 Minimum Cost to Make at Least One Valid Path in a Grid (0-1 BFS) |

## What to say in the interview
- "Weights differ, so BFS isn't enough. They're non-negative, so Dijkstra works: the min-heap always expands the closest node, and once popped its distance is final."
- When there's a limit on edges/stops, explain why plain Dijkstra fails (a cheaper path may use too many stops) and switch to Bellman-Ford or a state with stops.

## Where it goes in this repo
Topic folder: `graphs` (e.g. `graphs/dijkstra`).
