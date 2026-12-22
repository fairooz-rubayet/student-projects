# pomodoro-cli

A terminal Pomodoro timer with a testable state-machine engine and
persistent session stats (JSON). The engine advances via `tick(seconds)`,
so its logic is unit-tested without waiting real minutes; the CLI ticks
once per second.

## Usage

```bash
python pomodoro.py start --work 25 --break 5 --cycles 4
python pomodoro.py stats
```

Stats persist to `pomodoro-stats.json` (sessions, total focus seconds,
completed cycles).

## Tests

```bash
python -m unittest discover -s tests -v
```

## License

MIT, see LICENSE.
