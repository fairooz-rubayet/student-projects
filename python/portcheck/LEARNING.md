# portcheck

**Difficulty:** Beginner  
**Location:** `python/portcheck/` in this consolidation; original repository: https://github.com/fairooz-rubayet/portcheck (history preserved via `git subtree`).

Concurrent TCP port scanner with banner grabbing. Python stdlib, authorised hosts only.

## Learning objectives

- Concurrent TCP port scanner with best-effort service banner grabbing.
- Pure Python 3 standard library.

## Run it

```bash
cd python/portcheck
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add a UDP probe mode.
2. Match banners against known service signatures.
3. Test behaviour with a slow banner server (timeout < banner delay).

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
