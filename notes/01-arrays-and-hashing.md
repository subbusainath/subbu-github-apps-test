# 01. Arrays and hashing

## The idea in one line
Trade memory for speed: store what you've seen in a hash map or set so that "have I seen X?" or "how many X?" becomes O(1) instead of a scan.

## How it works
A hash map turns a key into an array index (via a hash function), so lookup, insert and delete are O(1) on average. Most O(n^2) "compare every pair" brute forces become O(n) once you remember the past in a map.

Worked example, **Two Sum** (`nums = [2, 7, 11, 15], target = 9`):
- Brute force: check every pair, O(n^2).
- Hashing: walk once. At each `x`, ask "have I already seen `target - x`?"
  - i=0, x=2: need 7, not seen. Store {2: 0}.
  - i=1, x=7: need 2, seen at 0. Answer [0, 1].

The key question is always: **what do I need to remember about the past, and what do I look up with?**

## Recognise it
- "Find a pair/complement", "does any duplicate exist", "first unique", "most frequent"
- "Group items that are the same in some way" (anagrams, same pattern)
- "Count occurrences", "is X a permutation of Y"
- Brute force is nested loops where the inner loop is a *search*
- Constraint n up to 10^5 and the order of elements doesn't matter much

## Blueprint
1. Write the brute force and find the inner search ("for each x, look for y such that...").
2. Decide **key** and **value**:
   - Key: the thing you will look up (the complement, a canonical form, a value).
   - Value: what you need back (an index, a count, a list of members).
3. Decide **order**: look up first, then insert (avoids pairing an element with itself), or build the whole map first if you need full counts.
4. For grouping, design a **canonical key** that is identical for items in the same group (sorted string, count tuple, normalised pattern).
5. Return / collect the answer.

## Code template
```python
# Complement lookup (Two Sum family)
def two_sum(nums, target):
    seen = {}                       # value -> index
    for i, x in enumerate(nums):
        if target - x in seen:      # look up first
            return [seen[target - x], i]
        seen[x] = i                 # then insert
    return []

# Frequency counting
from collections import Counter
def top_k_frequent(nums, k):
    count = Counter(nums)
    buckets = [[] for _ in range(len(nums) + 1)]   # bucket sort by frequency
    for value, freq in count.items():
        buckets[freq].append(value)
    result = []
    for freq in range(len(buckets) - 1, 0, -1):
        for value in buckets[freq]:
            result.append(value)
            if len(result) == k:
                return result
    return result

# Grouping by canonical key
from collections import defaultdict
def group_anagrams(words):
    groups = defaultdict(list)
    for w in words:
        key = [0] * 26
        for c in w:
            key[ord(c) - ord('a')] += 1
        groups[tuple(key)].append(w)   # lists can't be keys; tuples can
    return list(groups.values())
```

## Variations
- **Set for existence**: Contains Duplicate, Longest Consecutive Sequence (only start counting at numbers with no `x - 1` in the set).
- **Counter / fixed array of 26** for letters: faster and smaller than a map when the alphabet is small.
- **Index map** (value -> last index) for "distance between equal values".
- **Bucket sort by frequency**: O(n) top-k when frequencies are bounded by n.
- **In-place hashing**: use the array itself as the hash table when values are in 1..n (First Missing Positive: mark index `v-1` as negative).
- **Encode/decode**: length-prefix strings (`"5#hello"`) so any character is safe.

## Complexity, the easy way
- One pass with O(1) map operations: **O(n) time**.
- Space: **O(number of distinct keys)**, at most O(n). With a 26-letter array it's O(1).
- Canonical key costs: sorting each word is O(L log L); a count tuple is O(L). For m words: O(m * L log L) vs O(m * L).
- Worst case hashing is O(n) per op (all collisions). Mention it only if asked.

## Edge cases and pitfalls
- Using an element with itself (Two Sum with `x = target/2`): look up **before** inserting.
- Mutable keys: Python lists and Java arrays can't be (useful) keys. Use a tuple / `Arrays.toString` / string.
- Java: `Integer` comparisons with `==` fail above 127; use `.equals`.
- Go map iteration order is random; Rust `HashMap` too. Sort if the output order matters.
- Empty input, all duplicates, negative numbers.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 217 Contains Duplicate, 242 Valid Anagram, 1 Two Sum, 383 Ransom Note |
| Medium | 49 Group Anagrams, 347 Top K Frequent Elements, 238 Product of Array Except Self, 36 Valid Sudoku, 128 Longest Consecutive Sequence, 271 Encode and Decode Strings, 380 Insert Delete GetRandom O(1) |
| Hard | 41 First Missing Positive, 149 Max Points on a Line |

## What to say in the interview
- "The brute force is O(n^2) because for each element I scan for its partner. A hash map remembers what I've seen, so the scan becomes O(1), giving O(n) time and O(n) space."
- Follow-up "can you do it in O(1) space?" Usually: sort + two pointers (O(n log n)), losing original indices.
- Follow-up "what if the data doesn't fit in memory?" Partition by hash into files, process each.

## Where it goes in this repo
Topic folder: `arrays` (e.g. `python/dsa/arrays/two_sum.py`).
