# DSA practice in 5 languages

Python, TypeScript, Java, Rust and Go. Each problem is solved once per language,
with tests beside it, so you can compare how the same idea reads in all five.
`binary_search` is included as a worked example of the pattern.

## Study notes

One notes file per DSA pattern (how it works, a blueprint for solving problems with it,
how to spot it, complexity, problems to practise) is in [notes/](notes/README.md).
Start with the [interview playbook](notes/00-interview-playbook.md).

## Layout

```
.
├── run_tests.sh                       # run one language or all five
├── python/                            # pytest
│   ├── pyproject.toml
│   ├── dsa/<topic>/<problem>.py
│   └── tests/<topic>/test_<problem>.py
├── typescript/                        # Vitest (+ tsc type check)
│   ├── package.json, tsconfig.json
│   ├── src/<topic>/<problem>.ts
│   └── tests/<topic>/<problem>.test.ts
├── java/                              # Maven + JUnit 5
│   ├── pom.xml
│   ├── src/main/java/dsa/<topic>/<Problem>.java
│   └── src/test/java/dsa/<topic>/<Problem>Test.java
├── rust/                              # cargo test
│   ├── Cargo.toml
│   ├── src/lib.rs                     # declares each topic module
│   └── src/<topic>/mod.rs, <problem>.rs   # tests live in the same file
└── go/                                # go test
    ├── go.mod
    └── <topic>/<problem>.go, <problem>_test.go
```

Use the same `<topic>` names in every language, for example `arrays`, `strings`,
`linked_lists`, `stacks_queues`, `trees`, `graphs`, `searching`, `sorting`,
`dynamic_programming`, `greedy`, `backtracking`, `heaps`. Keep them to lowercase
words joined by `_` so they work as Python, Java, Rust and Go package names.

## Requirements

| Language | Needs | Check with |
|---|---|---|
| Python | Python 3.10+ and pytest (`pip install pytest`) | `python3 -m pytest --version` |
| TypeScript | Node.js 20+ (npm installs the rest) | `node -v` |
| Java | JDK 17+ and Maven | `mvn -v` |
| Rust | Rust via [rustup](https://rustup.rs) | `cargo --version` |
| Go | Go 1.22+ | `go version` |

## Running tests

From the repository root:

```bash
./run_tests.sh                 # all five languages
./run_tests.sh python          # just one: python, typescript, java, rust or go
./run_tests.sh rust go         # any combination
```

Or inside a language folder, to run a single test while you work:

```bash
cd python     && python3 -m pytest tests/searching/test_binary_search.py
cd typescript && npm install && npx vitest run binarySearch   # or `npx vitest` to re-run on save
cd java       && mvn test -Dtest=BinarySearchTest
cd rust       && cargo test binary_search
cd go         && go test ./searching -run TestBinarySearch -v
```

## Adding a new problem

Say the problem is "two sum" under `arrays`:

1. **Python:** `python/dsa/arrays/two_sum.py` and `python/tests/arrays/test_two_sum.py`.
   Add an empty `python/dsa/arrays/__init__.py` the first time you use the topic.
2. **TypeScript:** `typescript/src/arrays/twoSum.ts` and `typescript/tests/arrays/twoSum.test.ts`.
3. **Java:** `java/src/main/java/dsa/arrays/TwoSum.java` (package `dsa.arrays`) and
   `java/src/test/java/dsa/arrays/TwoSumTest.java`.
4. **Rust:** `rust/src/arrays/two_sum.rs` with a `#[cfg(test)] mod tests` at the bottom.
   Register it: `pub mod two_sum;` in `rust/src/arrays/mod.rs`, and the first time,
   `pub mod arrays;` in `rust/src/lib.rs`.
5. **Go:** `go/arrays/two_sum.go` and `go/arrays/two_sum_test.go`, both `package arrays`.

Note the time and space complexity in a comment at the top of each solution, and
cover the edge cases in tests: empty input, a single element, duplicates, and the
first and last positions.
