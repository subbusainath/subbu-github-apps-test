# 18. Intervals

## The idea in one line
Sort intervals by start (or end), then sweep left to right comparing each interval with the last one you kept: almost every interval problem becomes a single pass.

## How it works
Two intervals `[a, b]` and `[c, d]` **overlap** when `a <= d and c <= b` (equivalently `max(a, c) <= min(b, d)`). After sorting by start, you only need to compare each interval with the **last merged one**, because anything earlier ends even sooner or has already been merged.

Merge example:
```
[[1,3],[2,6],[8,10],[15,18]]  (sorted by start)
keep [1,3]; [2,6] overlaps (2 <= 3) -> [1,6]
[8,10] doesn't (8 > 6) -> keep; [15,18] -> keep
result [[1,6],[8,10],[15,18]]
```

**Sweep line** (for "how many overlap at once"): turn each interval into events `(start, +1)` and `(end, -1)`, sort events, and keep a running count. The max count is the number of rooms/platforms needed.

## Recognise it
- Input is a list of `[start, end]` pairs: meetings, bookings, ranges, balloons
- "Merge overlapping", "insert an interval", "remove the minimum to make non-overlapping"
- "Can a person attend all meetings?", "minimum meeting rooms"
- "Free time across schedules", "intersection of two interval lists"
- Calendar booking with queries (sorted map or sweep)

## Blueprint
1. Ask: are endpoints inclusive? Does `[1,2]` and `[2,3]` count as overlapping? (It differs by problem.)
2. Sort:
   - **By start** for merging, inserting, and attending-all checks.
   - **By end** for "maximum non-overlapping" / "minimum to remove" / arrows (greedy, [17](17-greedy.md)).
3. Sweep, keeping the last kept interval (or the current end).
4. For "how many at once", use a min-heap of end times or a sweep of events.
5. For two sorted lists, use two pointers: advance the one that ends first.

## Code template
```python
# Merge intervals
def merge(intervals):
    intervals.sort(key=lambda x: x[0])
    merged = []
    for s, e in intervals:
        if merged and s <= merged[-1][1]:
            merged[-1][1] = max(merged[-1][1], e)
        else:
            merged.append([s, e])
    return merged

# Insert into sorted, non-overlapping intervals
def insert(intervals, new):
    res, i, n = [], 0, len(intervals)
    while i < n and intervals[i][1] < new[0]:        # entirely before
        res.append(intervals[i]); i += 1
    while i < n and intervals[i][0] <= new[1]:       # overlapping
        new = [min(new[0], intervals[i][0]), max(new[1], intervals[i][1])]; i += 1
    res.append(new)
    return res + intervals[i:]                       # entirely after

# Minimum meeting rooms: min-heap of end times
import heapq
def min_rooms(intervals):
    intervals.sort(key=lambda x: x[0])
    ends = []
    for s, e in intervals:
        if ends and ends[0] <= s:                    # a room has freed up
            heapq.heappop(ends)
        heapq.heappush(ends, e)
    return len(ends)

# Same thing with a sweep line
def min_rooms_sweep(intervals):
    events = sorted([(s, 1) for s, _ in intervals] + [(e, -1) for _, e in intervals])
    cur = best = 0                                   # (t, -1) sorts before (t, 1): free before take
    for _, delta in events:
        cur += delta
        best = max(best, cur)
    return best

# Intersection of two sorted interval lists
def intersect(A, B):
    i = j = 0
    res = []
    while i < len(A) and j < len(B):
        lo, hi = max(A[i][0], B[j][0]), min(A[i][1], B[j][1])
        if lo <= hi:
            res.append([lo, hi])
        if A[i][1] < B[j][1]:
            i += 1
        else:
            j += 1
    return res
```

## Variations
- **Non-overlapping Intervals (min removals)** = n - max non-overlapping (sort by end).
- **Minimum Arrows**: sort by end; shoot at the end of the first, skip all that start before it.
- **Employee Free Time**: merge all schedules, the gaps are free time.
- **Minimum Interval to Include Each Query**: sort queries and intervals, min-heap by size.
- **My Calendar**: sorted map / balanced BST of bookings, or a sweep with a `TreeMap` of deltas.

## Complexity, the easy way
- Sort **O(n log n)** + one pass O(n) = **O(n log n)**.
- Meeting rooms with a heap: O(n log n). Insert interval (already sorted): **O(n)**.
- Space: O(n) for the output (O(1) extra beyond the sort for merge).

## Edge cases and pitfalls
- Touching endpoints (`[1,2]`, `[2,3]`): overlap or not? Ask, and use `<` vs `<=` accordingly.
- Forgetting `max` when merging: `[1,10]` then `[2,3]` must stay `[1,10]`.
- Sorting by start when the greedy needs end (and vice versa).
- Mutating the input's inner lists when the caller still uses them.
- Empty list, one interval, all intervals identical, one interval containing all others.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 252 Meeting Rooms, 228 Summary Ranges |
| Medium | 56 Merge Intervals, 57 Insert Interval, 435 Non-overlapping Intervals, 253 Meeting Rooms II, 452 Minimum Number of Arrows, 986 Interval List Intersections, 729 My Calendar I, 1094 Car Pooling |
| Hard | 759 Employee Free Time, 1851 Minimum Interval to Include Each Query, 218 The Skyline Problem |

## What to say in the interview
- "After sorting by start, an interval can only overlap the most recent merged interval, so one pass is enough: O(n log n) overall for the sort."
- Clarify inclusive vs exclusive endpoints out loud at the start. Interviewers notice.

## Where it goes in this repo
Topic folder: `intervals`.
