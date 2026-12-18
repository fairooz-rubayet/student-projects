#!/usr/bin/env python3
"""stopwatch — a lap timer engine with an injectable clock.

The clock is a zero-arg callable returning seconds (time.monotonic by
default), so tests drive it with a fake clock — no sleeping, no flakiness.

Usage:
    python stopwatch.py run     # Enter = lap, Ctrl+C = stop and print splits
Stdlib only.
"""
import sys, time


def format_duration(seconds):
    m, s = divmod(int(seconds), 60)
    h, m = divmod(m, 60)
    if h:
        return f"{h}:{m:02d}:{s:02d}"
    return f"{m:02d}:{s:02d}"


class Stopwatch:
    def __init__(self, clock=time.monotonic):
        self._clock = clock
        self._started_at = None
        self._accumulated = 0.0
        self._laps = []  # cumulative elapsed at each lap

    @property
    def running(self):
        return self._started_at is not None

    def elapsed(self):
        if self._started_at is None:
            return self._accumulated
        return self._accumulated + (self._clock() - self._started_at)

    def start(self):
        if self.running:
            raise RuntimeError("already running")
        self._started_at = self._clock()

    def stop(self):
        if not self.running:
            raise RuntimeError("not running")
        self._accumulated = self.elapsed()
        self._started_at = None
        return self._accumulated

    def reset(self):
        self._started_at = None
        self._accumulated = 0.0
        self._laps = []

    def lap(self):
        if not self.running:
            raise RuntimeError("cannot lap a stopped stopwatch")
        self._laps.append(self.elapsed())
        return self._laps[-1]

    def laps(self):
        """Lap durations (each lap minus the previous lap mark)."""
        out, prev = [], 0.0
        for mark in self._laps:
            out.append(mark - prev)
            prev = mark
        return out


def main(argv=None):
    args = argv or sys.argv[1:]
    if not args or args[0] != "run":
        print("usage: python stopwatch.py run   (Enter = lap, Ctrl+C = stop)")
        return 2
    sw = Stopwatch()
    sw.start()
    print("running — press Enter for a lap, Ctrl+C to stop")
    try:
        while True:
            input()
            total = sw.lap()
            print(f"lap {len(sw.laps())}: split={format_duration(sw.laps()[-1])} total={format_duration(total)}")
    except (KeyboardInterrupt, EOFError):
        sw.stop()
        print(f"final: {format_duration(sw.elapsed())}")
        for i, split in enumerate(sw.laps(), 1):
            print(f"  lap {i}: {format_duration(split)}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
