#!/usr/bin/env python3
"""timediff — datetime/duration arithmetic from the command line.

Durations use compact units: 1w (week), 1d, 1h, 1m, 1s — combinable, e.g. 1h30m.

Usage:
    python timediff.py add 2026-01-01T09:00:00 1h30m
    python timediff.py diff 2026-01-01T00:00:00 2026-01-03T12:00:00
    python timediff.py business 2026-01-05 2026-01-09
Stdlib only.
"""
import argparse, re, sys
from datetime import date, datetime, timedelta

_UNIT = re.compile(r"(\d+(?:\.\d+)?)([wdhms])")
_SECONDS = {"w": 7 * 86400, "d": 86400, "h": 3600, "m": 60, "s": 1}


def parse_duration(spec):
    spec = spec.strip()
    if not spec:
        raise ValueError("empty duration")
    parts = _UNIT.findall(spec)
    if not parts or "".join(v + u for v, u in parts) != spec:
        raise ValueError(f"invalid duration: {spec!r} (try 1h30m, 2d, 90s)")
    return timedelta(seconds=sum(float(v) * _SECONDS[u] for v, u in parts))


def parse_dt(text):
    text = text.strip()
    try:
        return datetime.fromisoformat(text)
    except ValueError:
        return datetime.combine(date.fromisoformat(text), datetime.min.time())


def business_days_between(start, end):
    """Business days (Mon-Fri) in (start, end] — i.e. how many working
    days you pass when moving from start to end."""
    a, b = date.fromisoformat(str(start)[:10]), date.fromisoformat(str(end)[:10])
    if b < a:
        return -business_days_between(b, a)
    count, cur = 0, a
    while cur < b:
        cur += timedelta(days=1)
        if cur.weekday() < 5:
            count += 1
    return count


def fmt_duration(td):
    total = int(td.total_seconds())
    sign = "-" if total < 0 else ""
    total = abs(total)
    days, rem = divmod(total, 86400)
    hours, rem = divmod(rem, 3600)
    minutes, seconds = divmod(rem, 60)
    parts = []
    if days:
        parts.append(f"{days}d")
    if hours or parts:
        parts.append(f"{hours}h")
    parts.append(f"{minutes}m")
    parts.append(f"{seconds}s")
    return sign + "".join(parts)


def main(argv=None):
    ap = argparse.ArgumentParser(description="Datetime/duration calculator")
    sub = ap.add_subparsers(dest="cmd", required=True)
    p = sub.add_parser("add"); p.add_argument("when"); p.add_argument("duration")
    p = sub.add_parser("diff"); p.add_argument("start"); p.add_argument("end")
    p = sub.add_parser("business"); p.add_argument("start"); p.add_argument("end")
    args = ap.parse_args(argv)
    try:
        if args.cmd == "add":
            print((parse_dt(args.when) + parse_duration(args.duration)).isoformat())
        elif args.cmd == "diff":
            print(fmt_duration(parse_dt(args.end) - parse_dt(args.start)))
        else:
            print(business_days_between(args.start, args.end))
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    return 0


if __name__ == "__main__":
    sys.exit(main())
