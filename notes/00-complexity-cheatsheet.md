# Complexity, the easy way

## The three-step method for time

1. **Count the loops, and how far each one goes.** One loop over n is O(n). A loop inside a loop over n is O(n^2).
2. **Count what each iteration costs.** A hash lookup is O(1); a `sort` is O(n log n); slicing or copying a list of length k is O(k); `list.insert(0, x)` is O(n).
3. **Multiply nested costs, add sequential ones, keep the biggest term.** O(n log n) + O(n) = O(n log n).

### The "total work" trick (amortised analysis)
When a loop looks nested but the inner pointer **never moves backwards**, count total moves instead of multiplying:

- Sliding window: `right` moves n times total, `left` moves at most n times total. So O(n), not O(n^2).
- Monotonic stack: each element is pushed once and popped at most once. So O(n).
- BFS/DFS: each node is visited once, each edge is looked at once (twice if undirected). So O(V + E).

Ask: *"How many times, in total, can this line run over the whole algorithm?"*

### Recursion: count nodes in the call tree x work per node
- **Branching factor b, depth d:** about b^d calls. Fibonacci without memo: 2^n.
- **Memoised recursion:** number of distinct states x work per state. Fibonacci with memo: n states x O(1) = O(n).
- **Divide and conquer (halve and recurse twice, O(n) merge):** depth log n, O(n) work per level, so O(n log n). Merge sort.
- **Halve and recurse once:** O(log n) levels. Binary search.

### Backtracking
- Subsets: 2^n subsets, each copied in O(n), so O(n * 2^n).
- Permutations: n! of them, each O(n), so O(n * n!).
- Combinations of size k: C(n, k) x O(k).

## Space
Count everything you allocate **that grows with the input**:
- Extra arrays, hash maps, sets, heaps: their maximum size.
- **The recursion stack:** maximum depth of recursion. Balanced tree DFS = O(log n); skewed tree or linked list recursion = O(n).
- The output usually doesn't count (say so explicitly: "O(1) extra space, not counting the output").
- In-place algorithms that use a few variables: O(1).

## Use the input size to guess the target complexity

Most judges and interviewers assume about **10^8 simple operations per second**. So:

| n up to | Allowed time | Likely approach |
|---|---|---|
| 10 to 12 | O(n!) | Permutations, brute-force backtracking |
| 20 to 25 | O(2^n) | Subsets, bitmask DP |
| 100 to 500 | O(n^3) | Triple loop, interval DP, Floyd-Warshall |
| 1,000 to 5,000 | O(n^2) | 2D DP, all pairs |
| 10^5 to 10^6 | O(n log n) or O(n) | Sort, heap, binary search, two pointers, hashing |
| 10^9 and above | O(log n) or O(1) | Binary search, maths |

This is the single most useful trick in interviews: if n = 10^5, an O(n^2) answer will not pass, so don't spend time on it beyond naming it as the brute force.

## Cost of common operations

| Operation | Cost |
|---|---|
| Array index, hash get/put/contains (average) | O(1) |
| Append to dynamic array (amortised) | O(1) |
| Insert/delete at front of array | O(n) |
| Deque push/pop at either end | O(1) |
| Heap push / pop | O(log n) |
| Heap peek | O(1) |
| Build heap from list (`heapify`) | O(n) |
| Sort | O(n log n) |
| Binary search | O(log n) |
| Balanced BST (TreeMap, BTreeMap) get/put | O(log n) |
| String concatenation in a loop (Python, Java `+`) | O(n^2) total; use a list/StringBuilder |
| Slicing / substring of length k | O(k) |
| Trie insert/search of a word of length L | O(L) |
| Union-Find with path compression + rank | ~O(1) each (inverse Ackermann) |

## Common complexities, fastest to slowest

O(1) < O(log n) < O(sqrt n) < O(n) < O(n log n) < O(n^2) < O(n^3) < O(2^n) < O(n!)

## Saying it in the interview

Give the number **and the reason**:
> "O(n log n) time because of the sort; the two-pointer pass after it is O(n). O(1) extra space, or O(n) if the language's sort copies."

When there are two inputs, keep both letters: O(m + n), O(m * n), O(V + E). Don't collapse them into n.
