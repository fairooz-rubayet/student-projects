# expression-eval

**Difficulty:** Beginner  
**Location:** `java/expression-eval/` in this consolidation; original repository: https://github.com/fairooz-rubayet/expression-eval (history preserved via `git subtree`).

Safe arithmetic expression evaluator (shunting-yard) supporting + - * / % ^ and parentheses. Pure Java.

## Learning objectives

- Safe arithmetic expression evaluator (shunting-yard) supporting + - * / % ^ and parentheses.
- Pure Java.

## Run it

```bash
cd java/expression-eval
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Test power associativity (`2^3^2`) and document the chosen semantics.
2. Add variables (`x + 1` with a bindings map).
3. Discuss and implement one function call (e.g. `abs(...)`).

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
