# 06. Binary search

## The idea in one line
If you can ask a yes/no question whose answer flips **once** across the search space (no, no, no, yes, yes), you can find the flip point by halving the space each step: O(log n).

## How it works
Binary search is not really about sorted arrays. It's about a **monotonic predicate**: a function `ok(x)` that is false for small x and true for large x (or the reverse). Each step checks the middle and throws away the half that can't contain the boundary.

Example, first index with `nums[i] >= 5` in `[1, 3, 5, 5, 8]`:
```
lo=0, hi=5  mid=2  nums[2]=5 >= 5 -> hi=2
lo=0, hi=2  mid=1  nums[1]=3 <  5 -> lo=2
lo=2, hi=2  stop. answer 2
```
1,000,000 elements need only about 20 steps (2^20 is about 10^6).

## Recognise it
- Input **sorted** (or rotated sorted), and you need a value, a first/last position, or an insert point
- Required time is **O(log n)**, or n is up to 10^9 and you can't loop over it
- "**Minimum** speed / capacity / days such that it's **possible**" or "**maximum** X such that it still works": **binary search on the answer**
- "Minimise the maximum" or "maximise the minimum" (split array, aggressive cows)
- A matrix sorted by rows and columns
- Peak finding (the slope tells you which side to keep)

## Blueprint
1. Define the search space `[lo, hi]`: indices, or the range of possible answers (e.g., speed 1..max(piles)).
2. Write the predicate `ok(mid)` and check it's monotonic. Say it out loud: "if speed 6 works, speed 7 also works."
3. Pick **one template** and use it every time (below: find the first true, half-open `[lo, hi)`).
4. Update: if `ok(mid)`, the answer is `mid` or to the left: `hi = mid`. Else `lo = mid + 1`.
5. After the loop, `lo == hi` is the first true. Check whether it's in range / actually valid.

## Code template
```python
# The one template: smallest x in [lo, hi) with ok(x) True; returns hi if none
def first_true(lo, hi, ok):
    while lo < hi:
        mid = lo + (hi - lo) // 2      # no overflow in Java/Go/Rust
        if ok(mid):
            hi = mid
        else:
            lo = mid + 1
    return lo

# Classic search
def search(nums, target):
    i = first_true(0, len(nums), lambda m: nums[m] >= target)
    return i if i < len(nums) and nums[i] == target else -1

# Last position of target = first index with nums[m] > target, minus 1
def last_position(nums, target):
    i = first_true(0, len(nums), lambda m: nums[m] > target) - 1
    return i if i >= 0 and nums[i] == target else -1

# Binary search on the answer: Koko Eating Bananas
import math
def min_eating_speed(piles, h):
    def ok(speed):
        return sum(math.ceil(p / speed) for p in piles) <= h
    return first_true(1, max(piles) + 1, ok)

# Rotated sorted array: one half is always sorted
def search_rotated(nums, target):
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = (lo + hi) // 2
        if nums[mid] == target:
            return mid
        if nums[lo] <= nums[mid]:                  # left half sorted
            if nums[lo] <= target < nums[mid]:
                hi = mid - 1
            else:
                lo = mid + 1
        else:                                       # right half sorted
            if nums[mid] < target <= nums[hi]:
                lo = mid + 1
            else:
                hi = mid - 1
    return -1
```

## Variations
- **Lower/upper bound**: `bisect_left` / `bisect_right` in Python; `Arrays.binarySearch` in Java (returns `-(insertion point) - 1` when missing); `slice::partition_point` in Rust; `sort.Search` in Go.
- **Rotated array min**: compare `nums[mid]` with `nums[hi]`.
- **Peak element**: if `nums[mid] < nums[mid+1]`, a peak is to the right.
- **2D matrix**: treat as a flat array of m*n, index `mid // n, mid % n`.
- **Median of two sorted arrays**: binary search the partition of the smaller array.
- **Real numbers**: loop a fixed number of times (e.g., 100) instead of `lo < hi`.

## Complexity, the easy way
- The space halves each step: **O(log n)** steps.
- Binary search on the answer: **O(log(range) x cost of ok)**. Koko: log(max pile) x n.
- Space **O(1)** iterative; O(log n) if recursive.

## Edge cases and pitfalls
- **Infinite loops**: with `lo < hi` and `hi = mid`, you must use `lo = mid + 1` and the lower mid. Mixing templates is the #1 bug.
- Overflow: `(lo + hi) / 2` overflows `int` in Java/Go. Use `lo + (hi - lo) / 2`.
- Rust: `usize` underflow from `mid - 1` when mid = 0. The half-open template avoids it.
- Empty array, target smaller than all / larger than all, all equal values.
- Wrong bounds on the answer space (e.g., speed must start at 1, not 0, or you divide by zero).

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 704 Binary Search, 35 Search Insert Position, 278 First Bad Version, 69 Sqrt(x) |
| Medium | 74 Search a 2D Matrix, 875 Koko Eating Bananas, 153 Find Minimum in Rotated Sorted Array, 33 Search in Rotated Sorted Array, 34 Find First and Last Position, 981 Time Based Key-Value Store, 162 Find Peak Element, 1011 Capacity To Ship Packages Within D Days, 540 Single Element in a Sorted Array |
| Hard | 4 Median of Two Sorted Arrays, 410 Split Array Largest Sum, 154 Find Minimum in Rotated Sorted Array II |

## What to say in the interview
- "The predicate 'can finish with speed k' is monotonic: if k works, any larger k works. So I binary search on k from 1 to max pile. Each check is O(n), giving O(n log max)."
- Mention you use one template consistently to avoid off-by-one errors. Interviewers like that.

## Where it goes in this repo
Topic folder: `searching` (there is already a `binary_search` example in all five languages).
