# 10. Heaps and top-K

## The idea in one line
A heap gives you the smallest (or largest) item in O(1) and lets you add or remove items in O(log n): use it whenever you repeatedly need "the current best" from a changing collection.

## How it works
A binary heap is a complete binary tree stored in an array, where every parent is <= its children (min-heap). The root (`heap[0]`) is the minimum. Push = add at the end and sift up; pop = move the last to the root and sift down. Both are O(log n) because the tree height is log n.

**Top-K trick:** to find the k **largest** items, keep a **min**-heap of size k. Each new item pushes; if the size exceeds k, pop the smallest. At the end, the heap holds the k largest, and its root is the kth largest.
```
nums = [3, 2, 1, 5, 6, 4], k = 2
push 3 [3]; push 2 [2,3]; push 1 -> pop 1 [2,3]; push 5 -> pop 2 [3,5]
push 6 -> pop 3 [5,6]; push 4 -> pop 4 [5,6]   kth largest = 5
```

## Recognise it
- "K largest / smallest / closest / most frequent"
- "Kth largest element", in an array or a **stream**
- "Merge k sorted lists/arrays"
- "Median of a data stream" (two heaps)
- Scheduling: "always process the task with the earliest deadline / highest priority" (Task Scheduler, meeting rooms)
- Dijkstra and other greedy "cheapest next" algorithms ([15](15-shortest-paths.md))

## Blueprint
1. What's the "best" item, and min or max? Remember: **k largest -> min-heap of size k**, **k smallest -> max-heap of size k**.
2. What goes in the heap? Usually a tuple `(priority, tiebreak, item)`.
3. Decide the loop: push everything and pop k times (O(n + k log n) with heapify), or keep the heap at size k (O(n log k)).
4. For "merge k sorted", push the first element of each list with its list index; pop the min, push the next from the same list.
5. For streaming medians, keep a max-heap for the lower half and a min-heap for the upper half; rebalance so sizes differ by at most 1.

## Code template
```python
import heapq

# Kth largest: min-heap of size k
def kth_largest(nums, k):
    heap = []
    for x in nums:
        heapq.heappush(heap, x)
        if len(heap) > k:
            heapq.heappop(heap)
    return heap[0]

# Merge k sorted lists (of plain Python lists)
def merge_k(lists):
    heap = [(lst[0], i, 0) for i, lst in enumerate(lists) if lst]
    heapq.heapify(heap)
    out = []
    while heap:
        val, i, j = heapq.heappop(heap)
        out.append(val)
        if j + 1 < len(lists[i]):
            heapq.heappush(heap, (lists[i][j + 1], i, j + 1))
    return out

# Median of a stream: two heaps
class MedianFinder:
    def __init__(self):
        self.low = []    # max-heap via negatives
        self.high = []   # min-heap
    def add(self, x):
        heapq.heappush(self.low, -x)
        heapq.heappush(self.high, -heapq.heappop(self.low))   # move max of low to high
        if len(self.high) > len(self.low):
            heapq.heappush(self.low, -heapq.heappop(self.high))
    def median(self):
        if len(self.low) > len(self.high):
            return -self.low[0]
        return (-self.low[0] + self.high[0]) / 2
```

Language equivalents: Java `PriorityQueue` (min by default; `Collections.reverseOrder()` for max). Rust `BinaryHeap` (max by default; wrap in `std::cmp::Reverse` for min). Go `container/heap` (implement `Len`, `Less`, `Swap`, `Push`, `Pop`). TypeScript: none built in, write a small array-based heap and keep it in your repo.

## Variations
- **Max-heap in Python**: push `-x`.
- **Tie-breaking**: add a counter in the tuple so Python never compares the payload objects.
- **Lazy deletion**: mark removed items and skip them when they reach the top (sliding window median).
- **Quickselect**: O(n) average for the kth element, O(n^2) worst. Mention as an alternative.
- **Bucket sort** for top-k frequent: O(n).
- **Task Scheduler / Reorganize String**: max-heap by remaining count + a cooldown queue.

## Complexity, the easy way
- Push/pop: **O(log size)**. Peek: O(1). Heapify a list: **O(n)**.
- Keep the heap at size k: **O(n log k)** time, **O(k)** space. Better than sorting (O(n log n)) when k is small.
- Merge k lists with N total elements: **O(N log k)**.
- Two-heap median: add O(log n), median O(1).

## Edge cases and pitfalls
- Using a max-heap for k largest (works, but O(n log n) and O(n) space); the min-heap of size k is the expected answer.
- Python compares tuples element by element: if priorities tie and the next field is a non-comparable object (ListNode), it crashes. Add an index.
- k = 0, k > n, duplicates.
- Java: `PriorityQueue` comparator `(a, b) -> a - b` overflows for large ints; use `Integer.compare(a, b)`.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 703 Kth Largest Element in a Stream, 1046 Last Stone Weight |
| Medium | 215 Kth Largest Element in an Array, 973 K Closest Points to Origin, 347 Top K Frequent Elements, 621 Task Scheduler, 355 Design Twitter, 767 Reorganize String, 1642 Furthest Building You Can Reach, 2542 Maximum Subsequence Score |
| Hard | 295 Find Median from Data Stream, 23 Merge k Sorted Lists, 480 Sliding Window Median, 502 IPO |

## What to say in the interview
- "Sorting is O(n log n). A min-heap of size k is O(n log k) and works on a stream, because I never need all the data at once."
- Offer quickselect as the average O(n) alternative, and mention its worst case.

## Where it goes in this repo
Topic folder: `heaps`. In TypeScript, write `heaps/minHeap.ts` once and reuse it.
