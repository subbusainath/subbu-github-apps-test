# 05. Stack and monotonic stack

## The idea in one line
A stack remembers things in last-in, first-out order: perfect for matching (brackets), undo, nested structure, and, kept **monotonic**, for finding the next greater or smaller element in O(n).

## How it works
**Plain stack.** Push when something opens, pop when it closes. The top is always the most recent unfinished thing. Valid Parentheses: push `(`, `[`, `{`; on a closer, the top must be the matching opener.

**Monotonic stack.** Keep the stack sorted (say, decreasing values from bottom to top). When a new value arrives that is bigger than the top, the top has just found its **next greater element**: pop it and record the answer. Repeat until the top is bigger, then push.

Example, next greater element, `[2, 1, 5, 3, 6]`:
```
x=2: stack [2]
x=1: 1 < 2, push            stack [2, 1]
x=5: pops 1 (ans 5), pops 2 (ans 5), push   stack [5]
x=3: push                   stack [5, 3]
x=6: pops 3 (ans 6), pops 5 (ans 6), push   stack [6]
end: 6 has no greater -> -1
```
Store **indices** on the stack, not values, so you can compute distances and write into the answer array.

## Recognise it
- Brackets, nested expressions, "valid", "decode `3[a2[c]]`", path simplification
- "Evaluate expression" (Reverse Polish Notation, basic calculator)
- "Next greater / smaller element", "how many days until a warmer temperature"
- "Largest rectangle in histogram", "stock span", "trapped water"
- "Remove k digits to make the smallest number", "remove duplicate letters" (greedy + monotonic stack)
- Need min/max of everything pushed so far in O(1) (min stack)
- Recursion you need to make iterative (DFS)

## Blueprint (monotonic stack)
1. Decide what each element is looking for: next **greater** or next **smaller**? To the **right** or the **left**?
2. Choose the stack order:
   - Next greater: keep a **decreasing** stack; pop while `arr[top] < x`.
   - Next smaller: keep an **increasing** stack; pop while `arr[top] > x`.
3. When you pop, the popped element's answer is the current element (or index).
4. After popping, the element below the current one on the stack is its previous greater/smaller (useful for spans and histograms).
5. Elements left on the stack at the end have no answer (default -1 or n).

## Code template
```python
# Valid parentheses
def is_valid(s):
    pairs = {')': '(', ']': '[', '}': '{'}
    stack = []
    for c in s:
        if c in pairs:
            if not stack or stack.pop() != pairs[c]:
                return False
        else:
            stack.append(c)
    return not stack

# Next greater element to the right (indices on stack)
def next_greater(nums):
    ans = [-1] * len(nums)
    stack = []                         # indices, values decreasing
    for i, x in enumerate(nums):
        while stack and nums[stack[-1]] < x:
            ans[stack.pop()] = x
        stack.append(i)
    return ans

# Largest rectangle in histogram
def largest_rectangle(heights):
    stack, best = [], 0               # increasing heights
    for i, h in enumerate(heights + [0]):    # sentinel 0 flushes the stack
        while stack and heights[stack[-1]] > h:
            height = heights[stack.pop()]
            left = stack[-1] if stack else -1
            best = max(best, height * (i - left - 1))
        stack.append(i)
    return best

# Min stack: store (value, min so far)
class MinStack:
    def __init__(self): self.s = []
    def push(self, x): self.s.append((x, min(x, self.s[-1][1]) if self.s else x))
    def pop(self): self.s.pop()
    def top(self): return self.s[-1][0]
    def get_min(self): return self.s[-1][1]
```

## Variations
- **Circular array** (Next Greater Element II): loop `i` over `2n` and use `i % n`.
- **Monotonic deque** for sliding window max: pop from the back while smaller, pop from the front when out of the window.
- **Two stacks** for a queue (amortised O(1)).
- **Stack of (count, char)** for removing adjacent duplicates.
- **Calculator**: stack of numbers with pending sign; push/pop on parentheses.

## Complexity, the easy way
- Every element is **pushed once and popped at most once**, so even with the inner `while`, total time is **O(n)**.
- Space: **O(n)** worst case (e.g., strictly decreasing input never pops).

## Edge cases and pitfalls
- Popping an empty stack: always check `stack` before `stack[-1]`.
- Strict vs non-strict comparisons with duplicates (`<` vs `<=`) changes which equal element "wins". Think about it for histogram and count-of-subarrays problems.
- Forgetting the leftovers at the end (use a sentinel or a final loop).
- Storing values when you need indices.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 20 Valid Parentheses, 232 Implement Queue using Stacks, 496 Next Greater Element I, 1047 Remove All Adjacent Duplicates |
| Medium | 155 Min Stack, 150 Evaluate Reverse Polish Notation, 739 Daily Temperatures, 853 Car Fleet, 22 Generate Parentheses, 394 Decode String, 503 Next Greater Element II, 901 Online Stock Span, 402 Remove K Digits, 71 Simplify Path, 907 Sum of Subarray Minimums |
| Hard | 84 Largest Rectangle in Histogram, 85 Maximal Rectangle, 42 Trapping Rain Water, 224 Basic Calculator, 239 Sliding Window Maximum |

## What to say in the interview
- "Each element waits on the stack until something bigger arrives. Every element is pushed and popped once, so it's O(n), not O(n^2)."
- Say which invariant you keep: "the stack is always decreasing from bottom to top."

## Where it goes in this repo
Topic folder: `stacks_queues`.
