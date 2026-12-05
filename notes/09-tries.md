# 09. Tries (prefix trees)

## The idea in one line
Store many words in a tree of characters so that all words sharing a prefix share the same path: prefix lookups cost O(length of the word), regardless of how many words you stored.

## How it works
Each node has up to 26 children (one per letter) and an `end` flag that says "a word ends here".

Inserting `cat`, `car`, `dog`:
```
(root)
 ├─ c ─ a ─ t*
 │       └─ r*
 └─ d ─ o ─ g*
```
- `search("car")`: follow c, a, r; `r` is marked end: True.
- `startsWith("ca")`: follow c, a; the path exists: True.
- `search("ca")`: path exists, but `a` is not an end: False.

## Recognise it
- "Prefix", "starts with", "autocomplete", "search suggestions"
- A dictionary of words plus many lookups
- "Word search" in a grid for **many** words at once (trie + backtracking)
- "Wildcard `.` matches any letter"
- **Maximum XOR of two numbers**: a trie over bits (binary trie)
- "Replace words with their shortest root"

## Blueprint
1. Decide the node shape: `dict` of children (any alphabet) or a 26-array (faster, lowercase only).
2. Decide what each node stores: `end` flag, a word count, the full word (handy for grid search), or a prefix count.
3. Write `insert` (create nodes as you go), then `search`/`starts_with` (walk; fail on a missing child).
4. For wildcards, recurse: at `.`, try every child.
5. For grid search with many words, walk the trie **while** you DFS the grid, and prune the trie node when its word is found.

## Code template
```python
class TrieNode:
    def __init__(self):
        self.children = {}
        self.end = False

class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, word):
        node = self.root
        for c in word:
            node = node.children.setdefault(c, TrieNode())
        node.end = True

    def _walk(self, s):
        node = self.root
        for c in s:
            if c not in node.children:
                return None
            node = node.children[c]
        return node

    def search(self, word):
        node = self._walk(word)
        return node is not None and node.end

    def starts_with(self, prefix):
        return self._walk(prefix) is not None

# Wildcard search ('.' matches any letter)
def search_wild(node, word, i=0):
    if i == len(word):
        return node.end
    c = word[i]
    if c == '.':
        return any(search_wild(ch, word, i + 1) for ch in node.children.values())
    return c in node.children and search_wild(node.children[c], word, i + 1)
```

## Variations
- **Word Search II**: insert all words, DFS from each cell following trie edges; store `word` at the end node; delete it after finding to avoid duplicates.
- **Autocomplete / Search Suggestions**: walk the prefix, then DFS to collect up to 3 words in lexicographic order (iterate children sorted).
- **Binary trie** for max XOR: insert numbers bit by bit from the top bit; for each number, greedily go to the opposite bit.
- **Count prefixes**: store `count` at every node during insert.

## Complexity, the easy way
- Insert / search / startsWith a word of length L: **O(L)**.
- Building for N words with total length S: **O(S)** time and **O(S)** nodes worst case (times the alphabet size if you use 26-arrays: O(26 * S) memory).
- Wildcard search worst case: O(26^dots * L). Word Search II: roughly O(m * n * 4 * 3^(L-1)), with the trie pruning most branches.

## Edge cases and pitfalls
- Confusing "prefix exists" with "word exists": check the `end` flag.
- Empty string as a word (marks the root as end).
- Memory: 26-arrays per node blow up for large inputs; a map is smaller when the tree is sparse.
- Uppercase / non-letters with a 26-array: ask about the alphabet.

## Problems to practise
| Difficulty | Problem |
|---|---|
| Easy | 14 Longest Common Prefix (also solvable without a trie) |
| Medium | 208 Implement Trie, 211 Design Add and Search Words, 648 Replace Words, 1268 Search Suggestions System, 421 Maximum XOR of Two Numbers in an Array, 720 Longest Word in Dictionary |
| Hard | 212 Word Search II, 336 Palindrome Pairs |

## What to say in the interview
- "A hash set answers 'is this word present' in O(L) too, but it can't answer prefix queries without scanning every word. A trie answers both in O(L)."
- For Word Search II: "Searching each word separately repeats the grid DFS for shared prefixes. A trie lets one DFS search all words at once."

## Where it goes in this repo
Topic folder: `tries`.
