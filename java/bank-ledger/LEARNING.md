# bank-ledger

**Difficulty:** Beginner  
**Location:** `java/bank-ledger/` in this consolidation; original repository: https://github.com/fairooz-rubayet/bank-ledger (history preserved via `git subtree`).

Java bank account core: integer-cents balances, atomic transfers, transaction statements.

## Learning objectives

- A small Java bank-account core: integer-cents balances (never floating
point), deposit/withdraw/transfer with overdraft protection, atomic
transfers (validate before mutating either account), and a readable
per-account transaction log with statements.
- No dependencies, JDK 17+.

## Run it

```bash
cd java/bank-ledger
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add an overdraft limit with a fee test.
2. Add a date-range statement filter.
3. Concurrent-transfer test: total balance is conserved under parallel transfers.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
