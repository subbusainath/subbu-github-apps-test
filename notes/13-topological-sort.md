# 13. Topological sort

## The idea in one line
Order the nodes of a **directed acyclic graph** so every edge `u -> v` has `u` before `v`: repeatedly take a node with no remaining prerequisites (Kahn's algorithm). If you can't take all nodes, there's a cycle.

## How it works
**Kahn's algorithm (BFS on in-degrees).**
1. Count each node's in-degree (number of prerequisites).
2. Put all nodes with in-degree 0 in a queue: they can go first.
3. Pop a node, add it to the order, and "remove" its outgoing edges: decrement each neighbour's in-degree. Any neighbour that drops to 0 joins the queue.
4. If the order contains all n nodes, it's valid. Otherwise the leftover nodes are in a cycle.

```
Courses: 0 -> 1, 0 -> 2, 1 -> 3, 2 -> 3
indegree: 0:0  1:1  2:1  3:2
queue [0] -> take 0, now 1:0, 2:0 -> queue [1, 2]
take 1 -> 3:1;  take 2 -> 3:0 -> queue [3];  take 3
order: 0, 1, 2, 3   (all 4 nodes, no cycle)
```

**DFS version**: run DFS; when a node finishes (all descendants done), push it onto a list. Reverse the list. Use 3 colours to detect cycles ([12-graphs.md](12-graphs.md)).

## Recognise it
- "Prerequisites", "dependencies", "build order", "task scheduling with dependencies"
- "Can all courses be finished?" (cycle detection in a directed graph)
- "Find an order of characters from a sorted alien dictionary"
- "Longest path in a DAG", "minimum semesters / time to finish all tasks" (BFS by levels)
- Any DP over a DAG (process nodes in topological order)

## Blueprint
1. Turn the input into directed edges. **Check the direction**: `[a, b]` in Course Schedule means b -> a (b before a).
2. Build `graph` (adjacency list) and `indegree` for **all** n nodes (include isolated ones).
3. Queue all nodes with in-degree 0.
4. Pop, append to order, decrement neighbours, push new zeros.
5. If `len(order) < n`: cycle, no valid order.
6. For "minimum number of rounds", process the queue level by level and count levels.

## Code template
```python
from collections import deque

def topo_sort(n, edges):                 # edges: (u, v) means u before v
    graph = [[] for _ in range(n)]
    indegree = [0] * n
    for u, v in edges:
        graph[u].append(v)
        indegree[v] += 1
    q = deque(i for i in range(n) if indegree[i] == 0)
    order = []
    while q:
        u = q.popleft()
        order.append(u)
        for v in graph[u]:
            indegree[v] -= 1
            if indegree[v] == 0:
                q.append(v)
    return order if len(order) == n else []   # [] means a cycle

# Course Schedule II: prerequisites [a, b] means b -> a
def find_order(num_courses, prerequisites):
    return topo_sort(num_courses, [(b, a) for a, b in prerequisites])
```

## Variations
- **Alien Dictionary**: compare adjacent words; the first differing character gives an edge. Edge case: `"abc"` before `"ab"` is invalid.
- **Parallel Courses**: BFS levels = minimum semesters.
- **Lexicographically smallest order**: use a min-heap instead of a queue.
- **Longest path in a DAG**: DP in topological order: `dist[v] = max(dist[v], dist[u] + w)`.
- **Course Schedule IV** (is a prerequisite of): propagate reachability sets in topo order.

## Complexity, the easy way
- Building the graph: O(V + E). Each node enters the queue once, each edge is relaxed once: **O(V + E)** time.
- Space: **O(V + E)** for the graph, O(V) for in-degrees and the queue.
- With a heap for lexicographic order: O((V + E) log V).

## Edge cases and pitfalls
- Reversed edge direction (the most common bug).
- Nodes with no edges at all still belong in the order.
- Duplicate edges increase the in-degree twice: fine as long as you also add the edge twice.
- Multiple valid orders: tests should check validity, not one exact order.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Medium | 207 Course Schedule, 210 Course Schedule II, 1462 Course Schedule IV, 1136 Parallel Courses, 310 Minimum Height Trees (peel leaves, a similar idea), 802 Find Eventual Safe States, 2115 Find All Possible Recipes |
| Hard | 269 Alien Dictionary, 329 Longest Increasing Path in a Matrix, 1203 Sort Items by Groups Respecting Dependencies |

## What to say in the interview
- "This is cycle detection in a directed graph. Kahn's algorithm gives the order and detects the cycle at once: if fewer than n nodes come out, the rest are stuck in a cycle."
- O(V + E), and mention the DFS alternative.

## Where it goes in this repo
Topic folder: `graphs` (e.g. `graphs/course_schedule`).
