# 19. Bit manipulation

## The idea in one line
Treat integers as arrays of bits and use AND, OR, XOR and shifts to test, set and combine them in O(1); XOR in particular cancels pairs, and a bitmask can represent a whole subset in one integer.

## How it works
| Operator | Meaning | Use |
|---|---|---|
| `a & b` | 1 where both are 1 | test a bit, clear bits |
| `a \| b` | 1 where either is 1 | set a bit |
| `a ^ b` | 1 where they differ | toggle, cancel pairs |
| `~a` | flip all bits | masks |
| `a << k` | multiply by 2^k | build masks: `1 << i` |
| `a >> k` | divide by 2^k (floor) | read bits from the right |

**XOR facts** (the most-used trick): `x ^ x = 0`, `x ^ 0 = x`, and order doesn't matter. So XOR-ing a list where every number appears twice except one leaves the single one:
```
[4, 1, 2, 1, 2]  ->  4^1^2^1^2 = 4^(1^1)^(2^2) = 4^0^0 = 4
```

**Essential one-liners**
| Task | Expression |
|---|---|
| Is bit i set? | `(x >> i) & 1` |
| Set bit i | `x \| (1 << i)` |
| Clear bit i | `x & ~(1 << i)` |
| Toggle bit i | `x ^ (1 << i)` |
| Lowest set bit | `x & -x` |
| Clear lowest set bit | `x & (x - 1)` |
| Is power of two? | `x > 0 and x & (x - 1) == 0` |
| Count set bits | loop `x &= x - 1` until 0 (Kernighan) |
| Even / odd | `x & 1` |

## Recognise it
- "Every element appears twice/three times except one"
- "Without using extra space", "without + or -" (Sum of Two Integers)
- "Count bits", "Hamming distance", "reverse bits", "power of two/four"
- "Missing number" in 0..n (XOR the indices and the values)
- **Subsets with n <= 20**: iterate masks `0 .. 2^n - 1`; bitmask DP (`dp[mask]`)
- "Maximum XOR of two numbers" (binary trie, [09](09-tries.md))

## Blueprint
1. Write the numbers in binary for a small example; look at what happens bit by bit.
2. Ask: does XOR cancel the noise? Is each bit independent (process 32 bits one at a time)?
3. For subsets, map element i to bit i; a mask is a subset.
4. Watch the language's integer model (see pitfalls), especially for negative numbers.

## Code template
```python
def single_number(nums):                  # all twice except one
    res = 0
    for x in nums:
        res ^= x
    return res

def count_bits(x):                        # Kernighan: one loop per set bit
    count = 0
    while x:
        x &= x - 1
        count += 1
    return count

def counting_bits(n):                     # bits for 0..n: dp with x >> 1
    dp = [0] * (n + 1)
    for i in range(1, n + 1):
        dp[i] = dp[i >> 1] + (i & 1)
    return dp

def missing_number(nums):                 # 0..n with one missing
    res = len(nums)
    for i, x in enumerate(nums):
        res ^= i ^ x
    return res

def all_subsets(nums):                    # n <= 20
    n = len(nums)
    return [[nums[i] for i in range(n) if mask >> i & 1] for mask in range(1 << n)]

def single_number_ii(nums):               # all three times except one: count each bit mod 3
    res = 0
    for i in range(32):
        bit_sum = sum((x >> i) & 1 for x in nums) % 3
        if bit_sum:
            res |= 1 << i
    return res - (1 << 32) if res >= 1 << 31 else res   # back to a signed 32-bit value
```

## Variations
- **Single Number III** (two singles): XOR all to get `a ^ b`; split numbers by its lowest set bit; XOR each group.
- **Sum of Two Integers**: `sum = a ^ b`, `carry = (a & b) << 1`, repeat until carry is 0 (mask to 32 bits in Python).
- **Reverse Bits**: shift the result left, OR in the lowest bit of n, shift n right, 32 times.
- **Bitmask DP**: `dp[mask]` = best for the set of chosen items; transitions add one bit. Shortest Path Visiting All Nodes uses BFS over `(node, mask)`.
- **Gray code**: `i ^ (i >> 1)`.

## Complexity, the easy way
- Bit operations are **O(1)**. Loops over 32 or 64 bits are **O(1)** too (constant word size); say "O(32 * n) = O(n)".
- Kernighan's count: O(number of set bits).
- Iterating all masks: **O(2^n)**, times O(n) if you inspect each bit.

## Edge cases and pitfalls
- **Python ints are unbounded**: there's no 32-bit overflow, and `~x` is `-x - 1`. Mask with `& 0xFFFFFFFF` to simulate 32 bits, then convert back to signed.
- **Java**: `>>` keeps the sign, `>>>` fills with zeros. Use `>>>` for unsigned shifts.
- **Rust**: shifting by >= the bit width panics in debug; use `u32` and `count_ones()`, `trailing_zeros()`.
- **Go**: `^x` is bitwise NOT (there's no `~`); `&^` is AND NOT.
- **TypeScript**: bit operators convert to **32-bit signed** ints; use `>>> 0` for unsigned. Numbers above 2^31 behave unexpectedly.
- Operator precedence: `x & 1 == 0` parses as `x & (1 == 0)` in some languages. Use parentheses.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 136 Single Number, 191 Number of 1 Bits, 338 Counting Bits, 190 Reverse Bits, 268 Missing Number, 231 Power of Two, 461 Hamming Distance |
| Medium | 371 Sum of Two Integers, 7 Reverse Integer, 137 Single Number II, 260 Single Number III, 78 Subsets (bitmask version), 201 Bitwise AND of Numbers Range, 421 Maximum XOR of Two Numbers |
| Hard | 847 Shortest Path Visiting All Nodes, 1125 Smallest Sufficient Team |

## What to say in the interview
- "XOR cancels equal pairs and is order-independent, so XOR-ing everything leaves the single number: O(n) time, O(1) space, no hash set."
- Mention how your language represents integers if signs or overflow matter.

## Where it goes in this repo
Topic folder: `bit_manipulation`.
