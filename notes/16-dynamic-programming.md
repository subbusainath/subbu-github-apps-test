# 16. Dynamic programming

## The idea in one line
If a problem breaks into smaller versions of itself and those smaller versions **repeat**, solve each one once and store the answer. DP = recursion + memory.

## How it works
Two properties make DP work:
- **Optimal substructure**: the answer for a big input is built from answers for smaller inputs.
- **Overlapping subproblems**: the same smaller input comes up many times.

Climbing stairs (1 or 2 steps at a time): to reach step n, you came from n-1 or n-2.
```
ways(n) = ways(n-1) + ways(n-2),  ways(0) = 1, ways(1) = 1
```
Plain recursion recomputes `ways(3)` many times: O(2^n). Storing each result makes it O(n).

Two ways to write the same DP:
- **Top-down (memoisation)**: write the recursion, add a cache. Easiest to get right in an interview.
- **Bottom-up (tabulation)**: fill an array from the base cases upward. No recursion limit; easier to optimise space.

## Recognise it
- "**Number of ways** to...", "**minimum / maximum** cost / length / profit", "**is it possible** to..."
- Choices at each step (take/skip, go left/right, cut here or there) and you want the best total
- Brute force is exponential and you notice the same arguments repeating
- "Longest increasing / common subsequence", "edit distance", "knapsack", "coin change", "house robber", "partition"
- If it asks for **all** solutions (not count/best), it's backtracking ([11](11-backtracking.md))
- If a local choice is provably always right, it may be greedy ([17](17-greedy.md)). Try DP if greedy fails a small counterexample.

## Blueprint: the five questions
1. **State**: what is the smallest set of variables that describes a subproblem? Write it as a sentence: "`dp[i]` = max money robbing houses `0..i`".
2. **Transition**: how does `dp[state]` come from smaller states? Think about the **last choice**: "rob house i (then `dp[i-2] + nums[i]`) or skip it (`dp[i-1]`)."
3. **Base cases**: the smallest states you know directly (`dp[0]`, empty string, 0 capacity).
4. **Order**: compute states so dependencies are ready first (increasing i, or top-down with memo).
5. **Answer**: which state holds it (`dp[n-1]`, `dp[n][m]`, `max(dp)`)?

Then: write top-down first if unsure, then convert to bottom-up and reduce space if asked.

## The families (learn one representative of each)

| Family | State | Typical transition | Example |
|---|---|---|---|
| 1D linear | `dp[i]` = best up to i | from `dp[i-1]`, `dp[i-2]` | Climbing Stairs, House Robber, Decode Ways |
| Kadane (max subarray) | best ending at i | `max(x, prev + x)` | Maximum Subarray, Max Product Subarray |
| LIS | `dp[i]` = longest ending at i | max over j < i with `a[j] < a[i]` | Longest Increasing Subsequence |
| Unbounded knapsack | `dp[amount]` | try every coin | Coin Change, Coin Change II |
| 0/1 knapsack | `dp[i][cap]` or 1D backwards | take item i or not | Partition Equal Subset Sum, Target Sum |
| Two sequences | `dp[i][j]` on prefixes of a and b | match / insert / delete | LCS, Edit Distance |
| Grid paths | `dp[r][c]` | from top and left | Unique Paths, Min Path Sum |
| Interval | `dp[l][r]` on a range | split at k in between | Burst Balloons, Palindromic Substrings |
| State machine | `dp[i][state]` | hold / sold / cooldown | Stock problems |
| Bitmask | `dp[mask]` | add one item to the set | TSP-like, n <= 20 |
| Tree DP | return a tuple from DFS | combine children | House Robber III |

## Code template
```python
from functools import lru_cache

# Top-down: House Robber
def rob(nums):
    @lru_cache(None)
    def best(i):                        # max money from houses i..end
        if i >= len(nums):
            return 0
        return max(best(i + 1), nums[i] + best(i + 2))
    return best(0)

# Bottom-up with O(1) space
def rob_iter(nums):
    prev2 = prev1 = 0                   # dp[i-2], dp[i-1]
    for x in nums:
        prev2, prev1 = prev1, max(prev1, prev2 + x)
    return prev1

# Unbounded knapsack: Coin Change (min coins)
def coin_change(coins, amount):
    dp = [0] + [float('inf')] * amount
    for a in range(1, amount + 1):
        for c in coins:
            if c <= a:
                dp[a] = min(dp[a], dp[a - c] + 1)
    return dp[amount] if dp[amount] != float('inf') else -1

# 0/1 knapsack in 1D: iterate capacity BACKWARDS so each item is used once
def can_partition(nums):
    total = sum(nums)
    if total % 2:
        return False
    target = total // 2
    dp = [True] + [False] * target
    for x in nums:
        for s in range(target, x - 1, -1):
            dp[s] = dp[s] or dp[s - x]
    return dp[target]

# Two sequences: Longest Common Subsequence
def lcs(a, b):
    m, n = len(a), len(b)
    dp = [[0] * (n + 1) for _ in range(m + 1)]   # dp[i][j] for a[:i], b[:j]
    for i in range(1, m + 1):
        for j in range(1, n + 1):
            if a[i-1] == b[j-1]:
                dp[i][j] = dp[i-1][j-1] + 1
            else:
                dp[i][j] = max(dp[i-1][j], dp[i][j-1])
    return dp[m][n]

# Kadane: maximum subarray
def max_subarray(nums):
    best = cur = nums[0]
    for x in nums[1:]:
        cur = max(x, cur + x)           # extend or restart
        best = max(best, cur)
    return best
```

## Complexity, the easy way
**Time = number of states x work per state.** **Space = number of states** (or what you keep after optimising).
- House Robber: n states x O(1) = O(n) time; O(1) space with two variables.
- Coin Change: amount states x len(coins) = O(amount * coins).
- LCS / Edit Distance: m * n states x O(1) = O(m * n); space O(min(m, n)) with two rows.
- LIS: n states x n choices = O(n^2); O(n log n) with patience sorting + binary search.
- Interval DP: n^2 states x n split points = O(n^3).
- Top-down adds O(depth) recursion stack.

**Space-optimisation rule**: if `dp[i]` only reads `dp[i-1]` (and `dp[i-2]`), keep only those rows/values.

## Edge cases and pitfalls
- Unclear state definition: write it as a sentence before any code.
- Off-by-one with `dp` sized n + 1 (prefix of length i) vs n (index i). Pick one and say it.
- 0/1 knapsack in 1D iterating forward lets an item be used twice (that's unbounded knapsack).
- "Count ways" order: Coin Change II (combinations) loops coins **outside**, amounts inside; looping amounts outside counts permutations.
- Infinity sentinels: check before returning; in Java use a large value, not `MAX_VALUE` (adding 1 overflows).
- Python's `lru_cache` with mutable arguments fails: pass indices, not lists.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 70 Climbing Stairs, 746 Min Cost Climbing Stairs, 509 Fibonacci Number, 118 Pascal's Triangle |
| Medium (1D) | 198 House Robber, 213 House Robber II, 5 Longest Palindromic Substring, 647 Palindromic Substrings, 91 Decode Ways, 322 Coin Change, 152 Maximum Product Subarray, 139 Word Break, 300 Longest Increasing Subsequence, 416 Partition Equal Subset Sum, 53 Maximum Subarray |
| Medium (2D) | 62 Unique Paths, 1143 Longest Common Subsequence, 309 Stock with Cooldown, 518 Coin Change II, 494 Target Sum, 97 Interleaving String, 72 Edit Distance, 64 Minimum Path Sum, 221 Maximal Square |
| Hard | 115 Distinct Subsequences, 312 Burst Balloons, 10 Regular Expression Matching, 329 Longest Increasing Path in a Matrix, 123 Best Time to Buy and Sell Stock III |

## What to say in the interview
- Start with the recursion: "at house i, I either rob it or I don't." Then: "the same `i` is reached many ways, so I cache it: n states, O(1) each, O(n)."
- Then offer: "bottom-up, I only need the last two values, so space drops to O(1)."
- If stuck on the state, ask yourself: **"what do I need to know about the past to make the next choice?"** That's the state.

## Where it goes in this repo
Topic folder: `dynamic_programming`. A good exercise: write each problem twice, top-down and bottom-up, with the same tests.
