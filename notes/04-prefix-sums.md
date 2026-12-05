# 04. Prefix sums

## The idea in one line
Precompute running totals once so that the sum of any range is a subtraction: `sum(i..j) = prefix[j + 1] - prefix[i]`.

## How it works
`prefix[k]` = sum of the first k elements, with `prefix[0] = 0`.

```
nums   =    [3, 1, 4, 1, 5]
prefix = [0, 3, 4, 8, 9, 14]
sum(nums[1..3]) = prefix[4] - prefix[1] = 9 - 3 = 6   (1 + 4 + 1)
```

**Prefix sum + hash map** answers "how many subarrays sum to k" in O(n), even with negative numbers. A subarray `(i, j]` sums to k when `prefix[j] - prefix[i] = k`, i.e. `prefix[i] = prefix[j] - k`. So, walking left to right, count how many earlier prefixes equal `current - k`.

## Recognise it
- Many queries of "sum of range [i, j]" on an array that doesn't change
- "Number of subarrays with sum = k / divisible by k", **negatives allowed** (sliding window fails here)
- "Equal number of 0s and 1s" (map 0 to -1, then look for sum 0)
- "Product of array except self" (prefix and suffix products)
- 2D: "sum of a sub-rectangle"
- Range updates applied many times, then read once (difference array)

## Blueprint
1. Decide what accumulates: sum, count, XOR, product, parity.
2. Build `prefix` with a leading 0 (avoids special cases for ranges starting at 0).
3. For range queries: answer = `prefix[r + 1] - prefix[l]`.
4. For "count subarrays with property": keep a map `seen[prefix_value] = count`, start with `{0: 1}`, and at each step add `seen[current - k]` to the answer before inserting `current`.
5. For "longest subarray with property": store the **first index** of each prefix value instead of a count.

## Code template
```python
# Range sum queries
class RangeSum:
    def __init__(self, nums):
        self.prefix = [0]
        for x in nums:
            self.prefix.append(self.prefix[-1] + x)
    def query(self, l, r):            # inclusive
        return self.prefix[r + 1] - self.prefix[l]

# Count subarrays summing to k (negatives OK)
def subarray_sum(nums, k):
    seen = {0: 1}                     # empty prefix
    total = count = 0
    for x in nums:
        total += x
        count += seen.get(total - k, 0)
        seen[total] = seen.get(total, 0) + 1
    return count

# Difference array: add v to every index in [l, r], many times
def apply_updates(n, updates):
    diff = [0] * (n + 1)
    for l, r, v in updates:
        diff[l] += v
        diff[r + 1] -= v
    out, running = [], 0
    for i in range(n):
        running += diff[i]
        out.append(running)
    return out

# 2D prefix: P[i+1][j+1] = sum of rectangle (0,0)..(i,j)
def build_2d(grid):
    m, n = len(grid), len(grid[0])
    P = [[0] * (n + 1) for _ in range(m + 1)]
    for i in range(m):
        for j in range(n):
            P[i+1][j+1] = grid[i][j] + P[i][j+1] + P[i+1][j] - P[i][j]
    return P   # rect (r1,c1)-(r2,c2) = P[r2+1][c2+1]-P[r1][c2+1]-P[r2+1][c1]+P[r1][c1]
```

## Variations
- **Modulo prefix**: subarrays divisible by k, use `total % k` as the key (careful with negative mod in Java/Go/Rust/TS: use `((t % k) + k) % k`).
- **Prefix XOR**: XOR of range = `px[r+1] ^ px[l]`.
- **Prefix and suffix products**: Product of Array Except Self, without division.
- **Pivot index**: left sum == total - left sum - nums[i].

## Complexity, the easy way
- Build: one pass, **O(n)** time, **O(n)** space.
- Each query: **O(1)**.
- With a hash map: **O(n)** time, **O(n)** space.
- 2D: build O(m * n), query O(1).
- Compare: without prefixes, q queries cost O(q * n); with them, O(n + q).

## Edge cases and pitfalls
- Forgetting the initial `{0: 1}`, which misses subarrays starting at index 0.
- Inserting the current prefix **before** looking up (counts the empty subarray).
- Overflow of running totals in Java/Go/Rust: use `long` / `i64`.
- If the array changes between queries, prefix sums are stale: use a Fenwick or segment tree.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 303 Range Sum Query - Immutable, 724 Find Pivot Index, 1480 Running Sum of 1d Array |
| Medium | 560 Subarray Sum Equals K, 238 Product of Array Except Self, 525 Contiguous Array, 974 Subarray Sums Divisible by K, 304 Range Sum Query 2D, 523 Continuous Subarray Sum, 1109 Corporate Flight Bookings |
| Hard | 363 Max Sum of Rectangle No Larger Than K, 1074 Number of Submatrices That Sum to Target |

## What to say in the interview
- "Sliding window doesn't work because of negative numbers: growing the window might reduce the sum. Prefix sums turn 'subarray sums to k' into 'two prefixes differ by k', which a hash map finds in O(1)."
- Follow-up "what if the array is updated?" Fenwick tree (Binary Indexed Tree): O(log n) update and query.

## Where it goes in this repo
Topic folder: `prefix_sums`.
