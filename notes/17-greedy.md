# 17. Greedy

## The idea in one line
At each step, make the choice that looks best right now and never revisit it. It only works when you can argue that the local best choice can't hurt the final answer.

## How it works
Greedy is fast and short, but often **wrong**. The skill is knowing when it's safe. Two ways to convince yourself (and the interviewer):
- **Exchange argument**: take any optimal solution; show you can swap its first choice for the greedy choice without making it worse. So some optimal solution starts with the greedy choice.
- **"Stays ahead"**: show that after each step, greedy is at least as far along as any other strategy.

Example, **Jump Game** (`nums[i]` = max jump from i). Track the farthest index reachable so far:
```
nums = [2, 3, 1, 1, 4]
i=0: farthest = 0+2 = 2
i=1: farthest = max(2, 1+3) = 4  >= last index -> True
```
If you ever reach an `i > farthest`, you're stuck.

Counterexample habit: Coin Change with coins `[1, 3, 4]`, amount 6. Greedy takes 4 + 1 + 1 (3 coins); best is 3 + 3 (2 coins). So Coin Change needs DP. Always try a small counterexample before committing to greedy.

## Recognise it
- "Maximum number of non-overlapping intervals / meetings" (sort by **end** time)
- "Minimum number of jumps / arrows / platforms / refuels"
- "Can you reach the end", "gas station", "assign cookies to children"
- Sorting by one key makes the decision obvious
- Kadane's max subarray (restart when the running sum goes negative) is a greedy-flavoured DP
- Huffman coding, task scheduling by deadline, Dijkstra and MST algorithms are greedy

## Blueprint
1. Find the brute force or DP. Greedy is an optimisation of it.
2. Propose a greedy rule: "take the one that ends earliest", "always go as far as possible", "give the smallest cookie that satisfies".
3. **Try to break it** with 2 to 3 small examples. If it breaks, go to DP.
4. Justify it in one or two sentences (exchange argument).
5. Usually: **sort**, then one pass keeping a running value (farthest, current end, count, balance).

## Code template
```python
# Jump Game: can reach the end?
def can_jump(nums):
    farthest = 0
    for i, x in enumerate(nums):
        if i > farthest:
            return False
        farthest = max(farthest, i + x)
    return True

# Jump Game II: minimum jumps (BFS by ranges)
def jump(nums):
    jumps = cur_end = farthest = 0
    for i in range(len(nums) - 1):
        farthest = max(farthest, i + nums[i])
        if i == cur_end:                # must jump now
            jumps += 1
            cur_end = farthest
    return jumps

# Gas Station: if total gas >= total cost, the answer exists;
# start after the last point where the running tank went negative
def can_complete_circuit(gas, cost):
    if sum(gas) < sum(cost):
        return -1
    tank = start = 0
    for i in range(len(gas)):
        tank += gas[i] - cost[i]
        if tank < 0:
            start, tank = i + 1, 0
    return start

# Max non-overlapping intervals: sort by end
def max_non_overlapping(intervals):
    count, end = 0, float('-inf')
    for s, e in sorted(intervals, key=lambda x: x[1]):
        if s >= end:
            count += 1
            end = e
    return count
```

## Variations
- **Partition Labels**: record the last index of each char; cut when `i == max_last_seen`.
- **Hand of Straights**: sort, always start a group from the smallest remaining card.
- **Valid Parenthesis String**: track the range `[low, high]` of possible open counts.
- **Two-sided passes**: Candy (left-to-right, then right-to-left, take the max).
- **Greedy + heap**: IPO, Furthest Building, Course Schedule III (take, and drop the worst when over budget).
- **Merge Triplets**: keep only triplets that don't exceed the target in any position.

## Complexity, the easy way
- Usually **O(n log n)** for the sort + **O(n)** for the pass.
- With a heap: O(n log n).
- Space: O(1) to O(n), plus the sort.

## Edge cases and pitfalls
- Greedy without proof: interviewers will ask "why is this correct?" Have the one-sentence argument ready.
- Sorting by the wrong key (start vs end for interval scheduling).
- Ties: decide which way to break them and check it matters.
- Empty input, a single element, everything equal.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 455 Assign Cookies, 860 Lemonade Change, 122 Best Time to Buy and Sell Stock II |
| Medium | 55 Jump Game, 45 Jump Game II, 134 Gas Station, 846 Hand of Straights, 1899 Merge Triplets, 763 Partition Labels, 678 Valid Parenthesis String, 435 Non-overlapping Intervals, 452 Minimum Arrows to Burst Balloons, 53 Maximum Subarray |
| Hard | 135 Candy, 630 Course Schedule III, 330 Patching Array |

## What to say in the interview
- "I'll try greedy: always ... . Quick check against a small case ... works. Why it's safe: any optimal solution can swap its first choice for mine without getting worse."
- If you can't justify it, say so and fall back to DP. That's a strong answer, not a weak one.

## Where it goes in this repo
Topic folder: `greedy`.
