# hashchain-ledger

**Difficulty:** Beginner  
**Location:** `python/hashchain-ledger/` in this consolidation; original repository: https://github.com/fairooz-rubayet/hashchain-ledger (history preserved via `git subtree`).

Tamper-evident append-only ledger using a SHA-256 hash chain. Python stdlib.

## Learning objectives

- A tamper-evident, append-only ledger: every entry is SHA-256 chained to the
previous entry's hash, so editing history breaks verification at exactly
that block.
- JSON Lines storage, pure Python 3 standard library.

## Run it

```bash
cd python/hashchain-ledger
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Include a timestamp in each hashed entry.
2. Make verify report the index of the first broken link.
3. Add export/import of the chain file.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
