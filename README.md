# taskqueue

A priority task queue in Java: lowest priority number runs first, FIFO
within equal priorities, bounded retries with a dead-letter list for tasks
that keep failing. No dependencies — JDK 17+.

## Build, test, run

```bash
javac -d out src/*.java tests/TestMain.java
java -cp out TestMain         # 10 checks
java -cp out TaskQueueDemo    # ordering + retry demo
```

## License

MIT — see LICENSE.
