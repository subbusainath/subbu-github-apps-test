# Interview playbook: the method for any coding question

Every pattern note has its own blueprint. This file is the outer loop you wrap around it. Interviewers grade four things: **problem solving, coding, testing, and communication**. A correct answer you never explained scores lower than a near-correct one you talked through clearly.

## The six steps (roughly 45 minutes)

| Step | Time | What you do |
|---|---|---|
| 1. Understand | 3-5 min | Restate the problem, ask questions, write 2 examples |
| 2. Match | 2-3 min | Name candidate patterns from the signals |
| 3. Plan | 5-8 min | Brute force first, then improve; agree on the approach |
| 4. Code | 15-20 min | Write clean code, narrate as you go |
| 5. Test | 5 min | Trace one example by hand, then edge cases |
| 6. Analyse | 2 min | State time and space, then trade-offs and follow-ups |

### 1. Understand
Ask before you assume. The standard questions:
- How big is the input? (This decides which complexity is allowed.)
- Can values be negative, zero, duplicated? Can the input be empty?
- Is the input sorted? Can I modify it in place?
- What do I return if there is no answer: -1, empty list, exception?
- Is there exactly one answer, or could there be many? Any order required?
- Characters: only lowercase a-z, or any Unicode?

Write one normal example and one tricky example in the editor. Work the normal example out by hand: how you do it by hand is often the algorithm.

### 2. Match the pattern
Say it out loud: *"The array is sorted and we need a pair, so this smells like two pointers. A hash map would also work in O(n) space."* Use the decision guide in [README.md](README.md).

### 3. Plan: brute force, then optimise
1. State the brute force and its complexity in one sentence. It shows you understood the problem and gives you a fallback.
2. Find the bottleneck: *what work is repeated?*
3. Remove it with a tool:

| Bottleneck | Tool |
|---|---|
| Searching for something again and again | Hash map/set, or sort + binary search |
| Recomputing a range sum | Prefix sums or a sliding window |
| Nested loop over pairs in a sorted array | Two pointers |
| Recomputing the same subproblem | Memoisation / DP |
| Repeatedly finding min or max | Heap |
| Repeatedly finding "next bigger" | Monotonic stack |

4. Get a nod from the interviewer before coding.

### 4. Code
- Write the function signature first, then the main loop, then fill in helpers.
- Use clear names (`left`, `right`, `window_count`, not `i`, `j`, `d`).
- Handle the empty/trivial case at the top.
- If you need a helper you haven't written, call it and say "I'll write `is_valid` next". Don't lose momentum.
- Keep talking: say what each block does, not every character.

### 5. Test
1. Trace your normal example through the code, writing variable values as you go.
2. Run the edge cases: empty, one element, all the same, already sorted, reverse sorted, negative numbers, very large values (overflow in Java/Go/Rust!).
3. If you find a bug, say so calmly and fix it. Finding your own bug is a positive signal.

### 6. Analyse
State time and space with the reasoning ("each element is pushed and popped at most once, so O(n)"). See [00-complexity-cheatsheet.md](00-complexity-cheatsheet.md). Then offer one follow-up yourself: "If the input were a stream, I'd..." or "If memory were tight, I'd...".

## If you get stuck

- Go back to the brute force and write it. Optimising working code is easier than inventing from nothing.
- Solve a smaller version: n = 1, 2, 3. Look for the pattern.
- Ask: *what if the input were sorted?* *what if I had a hash map?* *what if I went from the end?*
- Think about what a single extra pass could precompute (prefix sums, last-seen index, counts).
- Say what you are thinking. Interviewers give hints to people who think out loud.

## Language notes for the five languages in this repo

| | Watch out for |
|---|---|
| Python | Recursion limit (~1000): use iteration or `sys.setrecursionlimit` for deep DFS. `heapq` is min-heap only (negate for max). |
| TypeScript | No built-in heap or deque: say so and use an array, or write a small heap. `Map` keeps insertion order. Integer overflow above 2^53. |
| Java | `int` overflows at ~2.1e9: use `long` for sums and `left + (right - left) / 2`. `PriorityQueue`, `ArrayDeque`, `HashMap`. |
| Rust | Borrow checker makes linked lists and trees awkward (`Option<Box<..>>`, `Rc<RefCell<..>>`). `usize` underflows at 0 - 1: check before subtracting. `BinaryHeap` is max-heap (use `Reverse`). |
| Go | No generics-based heap: implement `container/heap` interface. Maps have random iteration order. Slices share memory: copy when you save a path in backtracking. |
