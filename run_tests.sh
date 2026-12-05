#!/usr/bin/env bash
# Run the tests for one language or all five.
#   ./run_tests.sh                 # all five
#   ./run_tests.sh python          # or: typescript, java, rust, go
#   ./run_tests.sh rust go         # any combination
set -euo pipefail
cd "$(dirname "$0")"

run_python()     { (cd python && python3 -m pytest); }
run_typescript() { (cd typescript && { [ -d node_modules ] || npm install --silent; } \
                     && npx tsc --noEmit && npx vitest run); }
run_java()       { (cd java && mvn -q test && echo "Java tests passed"); }
run_rust()       { (cd rust && cargo test --quiet); }
run_go()         { (cd go && go test ./...); }

if [ $# -eq 0 ]; then set -- python typescript java rust go; fi
for lang in "$@"; do
  echo "=== $lang ==="
  case "$lang" in
    python)        run_python ;;
    typescript|ts) run_typescript ;;
    java)          run_java ;;
    rust)          run_rust ;;
    go)            run_go ;;
    *) echo "Unknown language: $lang (use python, typescript, java, rust or go)"; exit 1 ;;
  esac
done
