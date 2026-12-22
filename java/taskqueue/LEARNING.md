# taskqueue

**Difficulty:** Beginner  
**Location:** `java/taskqueue/` in this consolidation; original repository: https://github.com/fairooz-rubayet/taskqueue (history preserved via `git subtree`).

Java priority task queue with FIFO tie-breaking, bounded retries and dead letters.

## Learning objectives

- A priority task queue in Java: lowest priority number runs first, FIFO
within equal priorities, bounded retries with a dead-letter list for tasks
that keep failing.
- No dependencies, JDK 17+.

## Run it

```bash
cd java/taskqueue
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add delayed tasks (run-at timestamp).
2. Inspect/requeue dead letters via the API, with tests.
3. Add cancellation of a queued task.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
