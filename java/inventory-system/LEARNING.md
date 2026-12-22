# inventory-system

**Difficulty:** Beginner  
**Location:** `java/inventory-system/` in this consolidation; original repository: https://github.com/fairooz-rubayet/inventory-system (history preserved via `git subtree`).

Stock inventory core: products, receive/ship, low-stock alerts, and valuation. Pure Java.

## Learning objectives

- Stock inventory core: products, receive/ship, low-stock alerts, and valuation.
- Pure Java.

## Run it

```bash
cd java/inventory-system
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add expiry dates with first-expiry-first-out picking.
2. Per-product low-stock thresholds.
3. Weighted-average valuation after a price change.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
