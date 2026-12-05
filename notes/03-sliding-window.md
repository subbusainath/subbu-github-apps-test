# 03. Sliding window

## The idea in one line
For problems about a **contiguous** subarray or substring, keep a window `[left, right]` and update its state incrementally as it slides, instead of recomputing every window from scratch.

## How it works
Brute force checks every subarray: O(n^2) windows, often O(n) each. A sliding window grows `right` one step at a time and shrinks `left` only when the window breaks a rule. Because both pointers only move forward, the total work is O(n).

Example, **longest substring without repeating characters**, `"abcabcbb"`:
- Grow right: `a`, `ab`, `abc` (length 3).
- Add `a` again: duplicate. Shrink left past the first `a`: window `bca`.
- Keep going; the best length stays 3.

The window keeps some **state** (a sum, a count map, number of distinct chars) that you can update in O(1) when one element enters or leaves.

## Recognise it
- "Longest / shortest / maximum / minimum **contiguous** subarray or substring" with a condition
- "At most K distinct", "without repeating", "containing all characters of T"
- "Subarray of size k" (fixed window)
- All values **non-negative** if the condition is about a sum (so growing never decreases the sum)

If values can be negative and you need "sum equals k", the window breaks: use prefix sums ([04](04-prefix-sums.md)).

## Blueprint
1. Fixed size k or variable size?
2. Define the **window state** (sum, `Counter`, distinct count, max in window).
3. Define the **valid condition** (e.g. "no char count > 1", "sum >= target").
4. Loop `right` over the array:
   - Add `arr[right]` to the state.
   - While the window is **invalid** (for "longest") or **valid** (for "shortest"), update the answer if needed and remove `arr[left]`, `left += 1`.
   - For "longest", update the answer after the while loop.
5. Return the answer.

Memory aid: **longest = shrink while invalid, then record. Shortest = record while valid, then shrink.**

## Code template
```python
# Variable window, LONGEST valid window
def longest_without_repeat(s):
    count = {}
    left = best = 0
    for right, c in enumerate(s):
        count[c] = count.get(c, 0) + 1
        while count[c] > 1:                 # invalid: shrink
            count[s[left]] -= 1
            left += 1
        best = max(best, right - left + 1)  # valid here
    return best

# Variable window, SHORTEST valid window
def min_subarray_len(target, nums):        # nums all positive
    left = total = 0
    best = float('inf')
    for right, x in enumerate(nums):
        total += x
        while total >= target:              # valid: record, then shrink
            best = min(best, right - left + 1)
            total -= nums[left]
            left += 1
    return 0 if best == float('inf') else best

# Fixed window of size k
def max_sum_k(nums, k):
    window = sum(nums[:k])
    best = window
    for right in range(k, len(nums)):
        window += nums[right] - nums[right - k]
        best = max(best, window)
    return best
```

## Variations
- **"Need" counter** (Minimum Window Substring): keep `need` counts from T and a `formed` counter of how many chars are satisfied; the window is valid when `formed == len(need)`.
- **Character replacement**: window valid if `length - max_freq <= k`. You don't need to decrease `max_freq` when shrinking (a known trick).
- **Exactly K** = atMost(K) - atMost(K - 1) (Subarrays with K Different Integers).
- **Max in window**: monotonic deque ([05-stack.md](05-stack.md)), Sliding Window Maximum.
- **Anagram/permutation in string**: fixed window of len(p) with counts compared to p.

## Complexity, the easy way
- `right` moves n times, `left` moves at most n times in total, so **O(n)** even with the inner `while`.
- Each step does O(1) work on the state (if the state is a 26-array or a map). If you compare two 26-arrays each step, it's O(26n) = O(n).
- Space: **O(size of the state)**: O(1) for a sum, O(alphabet) for counts, O(k) for a deque.

## Edge cases and pitfalls
- Negative numbers break the "shrink when the sum is too big" logic.
- Off-by-one on length: it's `right - left + 1`.
- Forgetting to remove the left element from the state before moving `left`.
- Deleting zero-count keys if you use `len(count)` as "distinct".
- Empty string, k larger than the array, k = 0.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 121 Best Time to Buy and Sell Stock, 643 Maximum Average Subarray I, 219 Contains Duplicate II |
| Medium | 3 Longest Substring Without Repeating Characters, 424 Longest Repeating Character Replacement, 567 Permutation in String, 209 Minimum Size Subarray Sum, 438 Find All Anagrams in a String, 904 Fruit Into Baskets, 1004 Max Consecutive Ones III |
| Hard | 76 Minimum Window Substring, 239 Sliding Window Maximum, 992 Subarrays with K Different Integers |

## What to say in the interview
- "The answer is a contiguous range, and once a window becomes invalid, any bigger window with the same left is also invalid. So I can move left forward and never back. Each index enters and leaves once: O(n)."
- Say why it's safe: the condition is **monotonic** in window size. That's the real requirement.

## Where it goes in this repo
Topic folder: `sliding_window`.
