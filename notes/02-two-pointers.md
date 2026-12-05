# 02. Two pointers

## The idea in one line
Use two indices that move toward each other (or in the same direction) so that each step throws away candidates you can prove are useless, turning an O(n^2) pair search into O(n).

## How it works
**Opposite ends (sorted array).** Put `left` at the start and `right` at the end. Look at `nums[left] + nums[right]`:
- Too small? The only way to grow the sum is to move `left` right (moving `right` left only shrinks it). So every pair using the current `left` is useless: discard it.
- Too big? Move `right` left by the same logic.

Example: `[1, 3, 4, 6, 9]`, target 10.
- 1 + 9 = 10. Found. (If target were 12: 1+9=10 < 12, left++; 3+9=12, found.)

**Same direction (fast/slow, read/write).** `fast` scans every element; `slow` marks where the next "kept" element should be written. Used for in-place removal and deduplication.

## Recognise it
- Input is **sorted** (or sorting it is OK) and you need a pair/triplet with a sum or difference
- "Palindrome", "reverse", "compare from both ends"
- "In place", "O(1) extra space", "remove duplicates", "move zeros"
- "Container", "trap water" (area depends on two ends)
- Merging two sorted arrays/lists

## Blueprint
1. Ask: is it sorted? If not, can I sort it (do I need original indices)?
2. Choose the shape:
   - **Opposite ends**: pair sums, palindromes, container area.
   - **Same direction (read/write)**: filtering in place.
   - **Two arrays**: one pointer in each (merge, intersection, subsequence check).
3. Write the **move rule** and justify it: "if the sum is too small, moving `left` is the only move that can help."
4. Decide the loop condition: `left < right` for pairs (an element can't pair with itself).
5. For k-sum, fix one element with an outer loop and run two pointers on the rest; skip duplicates.

## Code template
```python
# Opposite ends: pair with target sum in a sorted array
def pair_sum(nums, target):
    left, right = 0, len(nums) - 1
    while left < right:
        s = nums[left] + nums[right]
        if s == target:
            return [left, right]
        if s < target:
            left += 1
        else:
            right -= 1
    return []

# 3Sum: fix one, two-pointer the rest, skip duplicates
def three_sum(nums):
    nums.sort()
    res = []
    for i in range(len(nums) - 2):
        if i > 0 and nums[i] == nums[i - 1]:
            continue
        left, right = i + 1, len(nums) - 1
        while left < right:
            s = nums[i] + nums[left] + nums[right]
            if s < 0:
                left += 1
            elif s > 0:
                right -= 1
            else:
                res.append([nums[i], nums[left], nums[right]])
                left += 1
                while left < right and nums[left] == nums[left - 1]:
                    left += 1
    return res

# Same direction: remove duplicates in place, return new length
def remove_duplicates(nums):
    write = 0
    for read in range(len(nums)):
        if read == 0 or nums[read] != nums[read - 1]:
            nums[write] = nums[read]
            write += 1
    return write
```

## Variations
- **Palindrome check** with skips (Valid Palindrome II: allow one deletion, try both).
- **Container With Most Water**: move the shorter wall, because the area is capped by it.
- **Trapping Rain Water**: move the side with the smaller max; water at that side is decided.
- **Dutch National Flag** (Sort Colors): three pointers `low`, `mid`, `high`.
- **Two arrays**: merge sorted arrays from the back to avoid overwriting.
- Fast/slow pointers on linked lists are in [07-linked-list.md](07-linked-list.md).

## Complexity, the easy way
- Each step moves at least one pointer inward, and they meet after at most n steps: **O(n)**.
- Add **O(n log n)** if you sort first.
- k-sum: (k - 2) nested loops x O(n) two-pointer pass = **O(n^(k-1))**. 3Sum is O(n^2).
- Space: **O(1)** extra (plus whatever the sort uses).

## Edge cases and pitfalls
- Sorting destroys original indices. If you must return indices, store `(value, index)` pairs or use a hash map instead.
- Duplicate answers in 3Sum/4Sum: skip equal values after a match and for the fixed element.
- `left <= right` vs `left < right`: pairs need distinct elements, so `<`.
- Overflow in Java/Go/Rust when adding large values: use `long` / `i64`.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 125 Valid Palindrome, 26 Remove Duplicates from Sorted Array, 283 Move Zeroes, 88 Merge Sorted Array, 344 Reverse String |
| Medium | 167 Two Sum II, 15 3Sum, 11 Container With Most Water, 75 Sort Colors, 680 Valid Palindrome II, 18 4Sum, 16 3Sum Closest |
| Hard | 42 Trapping Rain Water |

## What to say in the interview
- "Because it's sorted, if the sum is too small, no pair using the current left element can work, so I can drop it. Each step drops one candidate, so it's O(n)."
- Compare with hashing: two pointers is O(1) space but needs sorted input; hashing is O(n) space and keeps indices.

## Where it goes in this repo
Topic folder: `two_pointers`.
