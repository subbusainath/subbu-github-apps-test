# 11. Backtracking

## The idea in one line
Build a solution one choice at a time; after exploring each choice, **undo** it and try the next. It's a depth-first search over a tree of decisions, with pruning to skip branches that can't work.

## How it works
Every backtracking problem has the same three parts:
- **State**: the partial solution so far (`path`).
- **Choices**: what you can add next.
- **Goal**: when `path` is a complete answer.

Subsets of `[1, 2, 3]` as a decision tree (include or skip each number):
```
                 []
          /              \
       [1]                []
      /    \            /    \
   [1,2]   [1]        [2]     []
   /  \    /  \      /  \    /  \
[1,2,3][1,2][1,3][1][2,3][2] [3] []
```
The **choose / explore / unchoose** loop is the core:
```
path.append(choice)   # choose
backtrack(...)        # explore
path.pop()            # unchoose
```

## Recognise it
- "Return **all** combinations / permutations / subsets / partitions / arrangements"
- "Generate all valid parentheses / IP addresses / palindrome partitions"
- Puzzles with constraints: N-Queens, Sudoku, word search in a grid
- Small n (usually <= 15 to 20): the answer itself is exponential, so the algorithm is too
- If it asks for the **count** or **best** rather than **all**, check DP first ([16](16-dynamic-programming.md))

## Blueprint
1. Define `backtrack(start or index, path, ...)`.
2. **Goal check** at the top: if complete, append a **copy** of `path` and return.
3. Loop over choices. Decide the choice rules:
   - **Subsets / combinations** (order doesn't matter): loop `i` from `start`, recurse with `i + 1` (or `i` if reuse is allowed).
   - **Permutations** (order matters): loop over all, skip used ones (`used[i]`).
4. **Prune** early: skip invalid choices (sum exceeds target, queen attacked).
5. **Duplicates in input**: sort first, then skip `i > start and nums[i] == nums[i-1]`.
6. Choose, recurse, unchoose.

## Code template
```python
# Subsets
def subsets(nums):
    res, path = [], []
    def bt(start):
        res.append(path[:])                 # every node is an answer
        for i in range(start, len(nums)):
            path.append(nums[i])
            bt(i + 1)
            path.pop()
    bt(0)
    return res

# Combination sum (reuse allowed), with pruning
def combination_sum(candidates, target):
    candidates.sort()
    res, path = [], []
    def bt(start, remaining):
        if remaining == 0:
            res.append(path[:]); return
        for i in range(start, len(candidates)):
            if candidates[i] > remaining:
                break                       # sorted, so the rest are too big
            path.append(candidates[i])
            bt(i, remaining - candidates[i])   # i, not i+1: reuse allowed
            path.pop()
    bt(0, target)
    return res

# Permutations
def permutations(nums):
    res, path, used = [], [], [False] * len(nums)
    def bt():
        if len(path) == len(nums):
            res.append(path[:]); return
        for i in range(len(nums)):
            if used[i]:
                continue
            used[i] = True; path.append(nums[i])
            bt()
            path.pop(); used[i] = False
    bt()
    return res

# Grid search (Word Search)
def exist(board, word):
    m, n = len(board), len(board[0])
    def dfs(r, c, k):
        if k == len(word):
            return True
        if not (0 <= r < m and 0 <= c < n) or board[r][c] != word[k]:
            return False
        tmp, board[r][c] = board[r][c], '#'          # mark visited
        found = any(dfs(r + dr, c + dc, k + 1) for dr, dc in ((1,0),(-1,0),(0,1),(0,-1)))
        board[r][c] = tmp                            # unmark
        return found
    return any(dfs(r, c, 0) for r in range(m) for c in range(n))
```

## Variations
- **Subsets II / Combination Sum II / Permutations II**: sort and skip duplicates at the same depth.
- **N-Queens**: sets for used columns, `r - c` diagonals, `r + c` anti-diagonals.
- **Palindrome partitioning**: choose the end of the next palindrome piece.
- **Letter combinations of a phone number**: one level per digit.
- **Sudoku**: try 1-9 per empty cell; prune with row/col/box sets.

## Complexity, the easy way
Count **leaves x cost per leaf**:
- Subsets: 2^n leaves x O(n) copy = **O(n * 2^n)**.
- Permutations: n! leaves x O(n) = **O(n * n!)**.
- Combinations of size k: **O(k * C(n, k))**.
- Grid word search: m * n starts x 4 * 3^(L-1) paths = **O(m * n * 3^L)**.
- Space: **O(depth)** for recursion and path (plus the output).

## Edge cases and pitfalls
- Appending `path` instead of `path[:]` / `new ArrayList<>(path)` / `path.clone()`. Every result ends up empty. In Go, `append([]int(nil), path...)`.
- Forgetting to undo the choice (or the visited mark).
- Duplicate results: sort + skip at the same level (`i > start`), not `i > 0`.
- Empty input: subsets returns `[[]]`.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 257 Binary Tree Paths, 401 Binary Watch |
| Medium | 78 Subsets, 39 Combination Sum, 46 Permutations, 90 Subsets II, 40 Combination Sum II, 47 Permutations II, 79 Word Search, 131 Palindrome Partitioning, 17 Letter Combinations of a Phone Number, 22 Generate Parentheses, 77 Combinations, 93 Restore IP Addresses |
| Hard | 51 N-Queens, 37 Sudoku Solver, 212 Word Search II |

## What to say in the interview
- "The output has 2^n subsets, so no algorithm can beat O(2^n); backtracking generates each one once."
- Point out your pruning: "since candidates are sorted, I break as soon as one exceeds the remaining target."

## Where it goes in this repo
Topic folder: `backtracking`. Tests: compare results as sorted lists of sorted lists, since order can vary.
