# pomodoro-cli

**Difficulty:** Beginner-intermediate  
**Location:** `python/pomodoro-cli/` in this consolidation; original repository: https://github.com/fairooz-rubayet/pomodoro-cli (history preserved via `git subtree`).

Terminal Pomodoro timer with a testable state-machine engine and persistent stats. Python.

## Learning objectives

- A terminal Pomodoro timer with a testable state-machine engine and
persistent session stats (JSON).
- The engine advances via `tick(seconds)`,
so its logic is unit-tested without waiting real minutes; the CLI ticks
once per second.

## Run it

```bash
cd python/pomodoro-cli
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add a long break after every N pomodoros.
2. Make the clock injectable so phase transitions are unit-testable without sleeping.
3. Test stats persistence across a day boundary.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
