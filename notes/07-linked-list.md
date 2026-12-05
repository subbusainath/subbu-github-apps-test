# 07. Linked list

## The idea in one line
Linked list problems are pointer-rewiring problems: draw boxes and arrows, use a **dummy head** to avoid special cases, and use **fast/slow pointers** to find middles and cycles.

## How it works
Each node holds a value and a `next` pointer. You can't index into it, so you walk it. Three tools solve almost everything:

1. **Dummy (sentinel) node** before the head, so inserting or deleting the first node is no different from any other.
2. **Reversal** with three pointers: `prev`, `curr`, `next`.
   ```
   None <- 1    2 -> 3        save nxt = curr.next
           prev curr          curr.next = prev
                              prev = curr; curr = nxt
   ```
3. **Fast and slow pointers** (Floyd's): fast moves 2 steps, slow moves 1.
   - When fast reaches the end, slow is at the **middle**.
   - If there's a cycle, fast will eventually **meet** slow inside it.
   - To find the cycle's start: reset one pointer to head, move both 1 step; they meet at the start.

## Recognise it
- The input is a `ListNode`
- "Reverse", "reorder", "merge", "remove the nth node from the end", "rotate"
- "Detect a cycle", "find the duplicate number" (array as implicit linked list, values as next pointers)
- "Middle", "palindrome list"
- LRU cache (hash map + doubly linked list)

## Blueprint
1. Draw 3 to 4 nodes on paper. Seriously: every pointer bug shows up on paper.
2. If the head can change, create `dummy = ListNode(0, head)` and return `dummy.next`.
3. Decide which tool: reverse, fast/slow, two-pass (count length first), or gap of n pointers.
4. Before you change `x.next`, **save** what you'll need after.
5. Check loop termination: `while curr` vs `while curr and curr.next` (fast/slow needs both).
6. Test with 0, 1, 2 nodes and with the operation on the first and last node.

## Code template
```python
class ListNode:
    def __init__(self, val=0, next=None):
        self.val, self.next = val, next

def reverse(head):
    prev, curr = None, head
    while curr:
        nxt = curr.next
        curr.next = prev
        prev, curr = curr, nxt
    return prev

def middle(head):                  # second middle for even length
    slow = fast = head
    while fast and fast.next:
        slow, fast = slow.next, fast.next.next
    return slow

def has_cycle(head):
    slow = fast = head
    while fast and fast.next:
        slow, fast = slow.next, fast.next.next
        if slow is fast:
            return True
    return False

def merge_two(a, b):
    dummy = tail = ListNode()
    while a and b:
        if a.val <= b.val:
            tail.next, a = a, a.next
        else:
            tail.next, b = b, b.next
        tail = tail.next
    tail.next = a or b
    return dummy.next

def remove_nth_from_end(head, n):
    dummy = ListNode(0, head)
    fast = slow = dummy
    for _ in range(n + 1):         # gap of n between them
        fast = fast.next
    while fast:
        fast, slow = fast.next, slow.next
    slow.next = slow.next.next
    return dummy.next
```

## Variations
- **Reorder list** = find middle + reverse second half + merge alternately (three tools combined).
- **Palindrome list** = find middle + reverse second half + compare.
- **Reverse in k-groups**: reverse k nodes at a time, reconnect with the previous group's tail.
- **Intersection of two lists**: walk A then B and B then A; pointers meet at the intersection (or both None).
- **Copy list with random pointer**: hash map old -> new, or interleave copies.
- **LRU cache**: doubly linked list for order + hash map key -> node; O(1) get/put.
- **Merge k sorted lists**: heap ([10-heaps.md](10-heaps.md)) or divide and conquer.

## Complexity, the easy way
- One walk = **O(n)**. A constant number of walks is still O(n).
- Pointer manipulation uses **O(1)** extra space. A recursive solution uses **O(n)** stack: mention it, and prefer iteration.
- Fast/slow cycle detection: O(n) time, O(1) space (vs a visited set: O(n) space).

## Edge cases and pitfalls
- Losing the rest of the list by overwriting `next` before saving it.
- `None.next` crashes: check `fast and fast.next`.
- Forgetting to set the new tail's `next` to None (creates a cycle).
- Rust: linked lists fight the borrow checker. Use `Option<Box<ListNode>>` and `take()`; practise reverse and merge there specifically.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 206 Reverse Linked List, 21 Merge Two Sorted Lists, 141 Linked List Cycle, 876 Middle of the Linked List, 234 Palindrome Linked List, 160 Intersection of Two Linked Lists |
| Medium | 143 Reorder List, 19 Remove Nth Node From End, 138 Copy List with Random Pointer, 2 Add Two Numbers, 142 Linked List Cycle II, 287 Find the Duplicate Number, 146 LRU Cache, 92 Reverse Linked List II, 24 Swap Nodes in Pairs |
| Hard | 23 Merge k Sorted Lists, 25 Reverse Nodes in k-Group, 460 LFU Cache |

## What to say in the interview
- "I'll use a dummy node so removing the head is not a special case."
- "Fast moves twice as fast, so when it reaches the end, slow has covered half: that's the middle, with O(1) space."

## Where it goes in this repo
Topic folder: `linked_lists`. Put a shared `ListNode` definition in the topic folder of each language.
