#!/usr/bin/env python3
"""habittracker — daily habit check-ins with streak calculation.

Storage is a small JSON file. Streak rule: the current streak counts
consecutive days ending today (or yesterday if today is not checked yet,
so a streak is not lost until a full day is missed).

Usage:
    python habittracker.py add read
    python habittracker.py check read
    python habittracker.py streak read
    python habittracker.py list
Stdlib only.
"""
import argparse, json, os, sys
from datetime import date, timedelta


def _parse(d):
    return date.fromisoformat(d) if isinstance(d, str) else d


class HabitTracker:
    def __init__(self, path=None):
        self.path = path
        self.data = {"habits": {}}
        if path and os.path.exists(path):
            with open(path, encoding="utf-8") as fh:
                self.data = json.load(fh)

    def _save(self):
        if self.path:
            with open(self.path, "w", encoding="utf-8") as fh:
                json.dump(self.data, fh, indent=2)

    def add_habit(self, name, on=None):
        if not name or name in self.data["habits"]:
            raise ValueError(f"habit exists or invalid name: {name!r}")
        self.data["habits"][name] = {
            "created": (_parse(on) or date.today()).isoformat(), "checkins": []}
        self._save()

    def checkin(self, name, on=None):
        if name not in self.data["habits"]:
            raise KeyError(f"unknown habit: {name}")
        day = (_parse(on) or date.today()).isoformat()
        days = self.data["habits"][name]["checkins"]
        if day not in days:
            days.append(day)
            days.sort()
        self._save()
        return day

    def _days(self, name):
        return sorted(_parse(d) for d in self.data["habits"][name]["checkins"])

    def current_streak(self, name, today=None):
        days = set(self._days(name))
        cur = _parse(today) or date.today()
        if cur not in days:
            cur -= timedelta(days=1)  # yesterday still alive
        streak = 0
        while cur in days:
            streak += 1
            cur -= timedelta(days=1)
        return streak

    def longest_streak(self, name):
        best = run = 0
        prev = None
        for d in self._days(name):
            run = run + 1 if prev is not None and (d - prev).days == 1 else 1
            best = max(best, run)
            prev = d
        return best

    def total(self, name):
        return len(self.data["habits"][name]["checkins"])


def main(argv=None):
    ap = argparse.ArgumentParser(description="Habit tracker")
    ap.add_argument("--file", default="habits.json")
    sub = ap.add_subparsers(dest="cmd", required=True)
    sub.add_parser("add").add_argument("name")
    sub.add_parser("check").add_argument("name")
    sub.add_parser("streak").add_argument("name")
    sub.add_parser("list")
    args = ap.parse_args(argv)
    tr = HabitTracker(args.file)
    try:
        if args.cmd == "add":
            tr.add_habit(args.name); print(f"added habit {args.name!r}")
        elif args.cmd == "check":
            print(f"checked in {args.name!r} on {tr.checkin(args.name)} (total {tr.total(args.name)})")
        elif args.cmd == "streak":
            print(f"{args.name}: current={tr.current_streak(args.name)} "
                  f"longest={tr.longest_streak(args.name)} total={tr.total(args.name)}")
        else:
            for n in sorted(tr.data["habits"]):
                print(n, f"total={tr.total(n)}")
    except (ValueError, KeyError) as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    return 0


if __name__ == "__main__":
    sys.exit(main())
