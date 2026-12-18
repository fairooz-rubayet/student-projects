#!/usr/bin/env python3
"""dicekit — dice notation roller (e.g. 2d6+3, 1d20, 4d6-2).

Usage:
    python dicekit.py 2d6+3
    python dicekit.py 1d20 --seed 42
Stdlib only.
"""
import argparse, random, re, sys

_NOTATION = re.compile(r"^\s*(\d*)d(\d+)\s*([+-]\s*\d+)?\s*$", re.IGNORECASE)


def parse(notation):
    m = _NOTATION.match(notation.strip())
    if not m:
        raise ValueError(f"invalid dice notation: {notation!r} (try 2d6+3)")
    count = int(m.group(1)) if m.group(1) else 1
    sides = int(m.group(2))
    modifier = int(m.group(3).replace(" ", "")) if m.group(3) else 0
    if not (1 <= count <= 100):
        raise ValueError("dice count must be between 1 and 100")
    if sides < 2:
        raise ValueError("a die needs at least 2 sides")
    return count, sides, modifier


def roll(notation, rng=None):
    """Return (total, rolls, modifier). rng needs a randint(a, b) method."""
    rng = rng or random.SystemRandom()
    count, sides, modifier = parse(notation)
    rolls = [rng.randint(1, sides) for _ in range(count)]
    return sum(rolls) + modifier, rolls, modifier


def main(argv=None):
    ap = argparse.ArgumentParser(description="Dice roller (2d6+3 style)")
    ap.add_argument("notation")
    ap.add_argument("--seed", type=int, help="seeded RNG for reproducible rolls")
    args = ap.parse_args(argv)
    rng = random.Random(args.seed) if args.seed is not None else None
    try:
        total, rolls, modifier = roll(args.notation, rng)
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    suffix = f" {modifier:+d}" if modifier else ""
    print(f"{args.notation}: rolls={rolls}{suffix} total={total}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
