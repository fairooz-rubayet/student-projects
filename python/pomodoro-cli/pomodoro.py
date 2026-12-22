#!/usr/bin/env python3
"""pomodoro, a terminal Pomodoro timer with persistent stats.

The engine is a pure state machine advanced by tick(seconds), so it is
fully testable without sleeping; the CLI just calls tick(1) each second.

Usage:
    python pomodoro.py start [--work MIN] [--break MIN] [--cycles N]
    python pomodoro.py stats [--file pomodoro-stats.json]
Stdlib only.
"""
import argparse, json, os, sys, time


class PomodoroEngine:
    def __init__(self, work_seconds=25 * 60, break_seconds=5 * 60, cycles=4):
        if work_seconds <= 0 or break_seconds < 0 or cycles < 1:
            raise ValueError("durations must be positive and cycles >= 1")
        self.work_seconds, self.break_seconds, self.cycles = work_seconds, break_seconds, cycles
        self.phase = "idle"            # idle | work | break | done
        self.remaining = work_seconds
        self.completed_cycles = 0
        self.total_focus_seconds = 0

    def start(self):
        if self.phase != "idle":
            raise RuntimeError("timer already started")
        self.phase = "work"
        self.remaining = self.work_seconds

    def tick(self, seconds=1):
        """Advance simulated time; returns list of phase-change events."""
        if seconds < 0:
            raise ValueError("seconds must be >= 0")
        events = []
        left = seconds
        while left > 0 and self.phase in ("work", "break"):
            step = min(left, self.remaining)
            self.remaining -= step
            left -= step
            if self.phase == "work":
                self.total_focus_seconds += step
            if self.remaining == 0:
                if self.phase == "work":
                    self.completed_cycles += 1
                    events.append("work-complete")
                    if self.completed_cycles >= self.cycles:
                        self.phase = "done"
                        events.append("all-complete")
                        break
                    self.phase = "break"
                    self.remaining = self.break_seconds
                    events.append("break-start")
                    if self.break_seconds == 0:
                        self.phase = "work"
                        self.remaining = self.work_seconds
                        events.append("work-start")
                else:  # break finished
                    self.phase = "work"
                    self.remaining = self.work_seconds
                    events.append("work-start")
        return events

    def snapshot(self):
        return {
            "phase": self.phase,
            "remaining_seconds": self.remaining,
            "work_seconds": self.work_seconds,
            "break_seconds": self.break_seconds,
            "cycles_target": self.cycles,
            "completed_cycles": self.completed_cycles,
            "total_focus_seconds": self.total_focus_seconds,
        }


def load_stats(path):
    if os.path.exists(path):
        with open(path, encoding="utf-8") as fh:
            return json.load(fh)
    return {"sessions": 0, "total_focus_seconds": 0, "completed_cycles": 0}


def save_session_stats(path, engine):
    stats = load_stats(path)
    stats["sessions"] += 1
    stats["total_focus_seconds"] += engine.total_focus_seconds
    stats["completed_cycles"] += engine.completed_cycles
    with open(path, "w", encoding="utf-8") as fh:
        json.dump(stats, fh, indent=2)
    return stats


def main(argv=None):
    ap = argparse.ArgumentParser(description="Terminal Pomodoro timer")
    sub = ap.add_subparsers(dest="cmd", required=True)
    p_start = sub.add_parser("start")
    p_start.add_argument("--work", type=int, default=25, help="work minutes (default 25)")
    p_start.add_argument("--break", dest="break_minutes", type=int, default=5, help="break minutes (default 5)")
    p_start.add_argument("--cycles", type=int, default=4)
    p_start.add_argument("--file", default="pomodoro-stats.json")
    p_stats = sub.add_parser("stats")
    p_stats.add_argument("--file", default="pomodoro-stats.json")
    args = ap.parse_args(argv)

    if args.cmd == "stats":
        print(json.dumps(load_stats(args.file), indent=2))
        return 0

    engine = PomodoroEngine(args.work * 60, args.break_minutes * 60, args.cycles)
    engine.start()
    print(f"work {args.work}m / break {args.break_minutes}m x{args.cycles}, Ctrl+C to stop")
    try:
        while engine.phase != "done":
            for ev in engine.tick(1):
                print(f"[{ev}] phase={engine.phase} remaining={engine.remaining}s", flush=True)
            time.sleep(1)
    except KeyboardInterrupt:
        print("\nstopped early")
    stats = save_session_stats(args.file, engine)
    print("session saved:", json.dumps(stats))
    return 0


if __name__ == "__main__":
    sys.exit(main())
