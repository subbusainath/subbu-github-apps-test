# DSA pattern notes

One file per pattern. Each file follows the same shape, so you always know where to look:

1. **The idea in one line**
2. **How it works**: the intuition, with a small worked example
3. **Recognise it**: the words and constraints in a problem that point to this pattern
4. **Blueprint**: the steps to follow in an interview, in order
5. **Code template**: a reusable skeleton (Python here; write it in all five languages in the practice folders)
6. **Variations** of the pattern
7. **Complexity, the easy way**: how to work out time and space for this pattern without guessing
8. **Edge cases and pitfalls**
9. **Problems to practise**, easy to hard, with LeetCode numbers
10. **What to say in the interview**: trade-offs and follow-up questions you will be asked
11. **Where it goes in this repo**: the `<topic>` folder name to use in all five languages

## Start here

| File | Read it for |
|---|---|
| [00-interview-playbook.md](00-interview-playbook.md) | The general method for any coding question, start to finish |
| [00-complexity-cheatsheet.md](00-complexity-cheatsheet.md) | How to calculate time and space for any solution |

## Patterns, in a good learning order

| # | Pattern | Topic folder | Use it when you see... |
|---|---|---|---|
| 01 | [Arrays and hashing](01-arrays-and-hashing.md) | `arrays` | "seen before?", counts, duplicates, grouping |
| 02 | [Two pointers](02-two-pointers.md) | `two_pointers` | sorted array, pairs, palindromes, in-place |
| 03 | [Sliding window](03-sliding-window.md) | `sliding_window` | longest/shortest contiguous subarray or substring |
| 04 | [Prefix sums](04-prefix-sums.md) | `prefix_sums` | many range-sum queries, "subarray sums to k" |
| 05 | [Stack and monotonic stack](05-stack.md) | `stacks_queues` | matching brackets, "next greater", undo |
| 06 | [Binary search](06-binary-search.md) | `searching` | sorted input, "minimum X such that...", O(log n) |
| 07 | [Linked list](07-linked-list.md) | `linked_lists` | pointer rewiring, cycles, middle node |
| 08 | [Trees: DFS and BFS](08-trees.md) | `trees` | hierarchy, BST, depth, paths, levels |
| 09 | [Tries](09-tries.md) | `tries` | prefixes, autocomplete, word dictionaries |
| 10 | [Heaps and top-K](10-heaps.md) | `heaps` | k largest/smallest, streaming median, merge k |
| 11 | [Backtracking](11-backtracking.md) | `backtracking` | "all combinations/permutations/subsets" |
| 12 | [Graphs: BFS and DFS](12-graphs.md) | `graphs` | grids, islands, connectivity, shortest unweighted path |
| 13 | [Topological sort](13-topological-sort.md) | `graphs` | dependencies, prerequisites, build order |
| 14 | [Union-Find](14-union-find.md) | `graphs` | dynamic connectivity, grouping, cycle in undirected graph |
| 15 | [Shortest paths (Dijkstra and friends)](15-shortest-paths.md) | `graphs` | weighted shortest path, cheapest route |
| 16 | [Dynamic programming](16-dynamic-programming.md) | `dynamic_programming` | "number of ways", "min/max cost", overlapping choices |
| 17 | [Greedy](17-greedy.md) | `greedy` | a local best choice that never needs undoing |
| 18 | [Intervals](18-intervals.md) | `intervals` | ranges, meetings, merging, overlaps |
| 19 | [Bit manipulation](19-bit-manipulation.md) | `bit_manipulation` | XOR tricks, subsets as masks, "no extra space" |

## Pick a pattern from the problem: a quick decision guide

Read the constraints first. The input size tells you which complexity is allowed (see the cheat sheet), and that rules most patterns in or out.

```
Is the input sorted, or can you sort it?
├─ Looking for a pair/triple with a target sum ......... Two pointers (02)
├─ Looking for a value or a boundary ................... Binary search (06)
└─ Answer is "smallest/largest X that works" ........... Binary search on the answer (06)

Contiguous subarray / substring?
├─ Longest/shortest with a condition, all values >= 0 .. Sliding window (03)
├─ Sum equals k, negatives allowed ..................... Prefix sum + hash map (04)
└─ Max sum of any subarray ............................. Kadane (16)

Need "have I seen this before?" in O(1) ................. Hash map / set (01)
"Next greater / smaller element", spans, histograms ..... Monotonic stack (05)
"K largest / smallest / most frequent", merge sorted .... Heap (10)
Every combination / permutation / arrangement ........... Backtracking (11)
Count ways, or min/max over choices that repeat ......... DP (16)
Grid or "connected" things ............................... BFS/DFS (12) or Union-Find (14)
Order with dependencies .................................. Topological sort (13)
Weighted edges, cheapest path ............................ Dijkstra (15)
Ranges with start and end ................................ Sort + intervals (18)
Prefix lookups on many words ............................. Trie (09)
```

## How to study each pattern

1. Read the note once, top to bottom.
2. Solve the first two "easy" problems without looking at the template, then compare.
3. Write the template from memory in all five languages in this repo, with tests.
4. Do the medium problems. For each, say out loud which recognition signal you spotted.
5. A week later, redo one hard problem cold. If you can't start it within five minutes, reread the Blueprint section.

Problem numbers are LeetCode numbers, written from memory. If one doesn't match its title, trust the title.
