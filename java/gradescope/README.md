# gradescope

A weighted grade book in Java: categories with weights, assignments,
category/overall percentages, letter grades, and a what-if calculator, "what do I need on the final to reach 85%?" No dependencies, JDK 17+.

Overall percent is the weight-normalized average over categories that have
at least one recorded assignment.

## Build, test, run

```bash
javac -d out src/*.java tests/TestMain.java
java -cp out TestMain          # 9 checks
java -cp out GradeScopeDemo    # sample book + what-if answer
```

## License

MIT, see LICENSE.
