#!/usr/bin/env python3
"""unitconvert — convert between common units (length, mass, data, temperature).

Usage:
    python unitconvert.py 100 C F
    python unitconvert.py 5 km miles
    python unitconvert.py --list
Stdlib only. Data units are decimal SI (KB = 1000 B); KiB/MiB are binary.
"""
import argparse, sys

# unit -> factor to the category base unit
LENGTH = {"m": 1.0, "km": 1000.0, "cm": 0.01, "mm": 0.001,
          "mi": 1609.344, "ft": 0.3048, "in": 0.0254, "yd": 0.9144}
MASS = {"kg": 1.0, "g": 0.001, "lb": 0.45359237, "oz": 0.028349523125, "t": 1000.0}
DATA = {"B": 1.0, "KB": 1000.0, "MB": 1000.0**2, "GB": 1000.0**3,
        "KiB": 1024.0, "MiB": 1024.0**2, "GiB": 1024.0**3}
TEMPERATURE = {"C", "F", "K"}
CATEGORIES = {"length": LENGTH, "mass": MASS, "data": DATA}
ALIASES = {"miles": "mi", "mile": "mi", "metre": "m", "metres": "m",
           "meter": "m", "meters": "m", "lbs": "lb", "kilogram": "kg",
           "kilometre": "km", "kilometer": "km", "celsius": "C",
           "fahrenheit": "F", "kelvin": "K", "byte": "B", "bytes": "B"}


def _norm(u):
    return ALIASES.get(u, u)


def _to_celsius(v, u):
    return {"C": v, "F": (v - 32) * 5 / 9, "K": v - 273.15}[u]


def _from_celsius(v, u):
    return {"C": v, "F": v * 9 / 5 + 32, "K": v + 273.15}[u]


def convert(value, frm, to):
    frm, to = _norm(frm), _norm(to)
    if frm in TEMPERATURE and to in TEMPERATURE:
        return _from_celsius(_to_celsius(value, frm), to)
    for units in CATEGORIES.values():
        if frm in units and to in units:
            return value * units[frm] / units[to]
    raise ValueError(f"cannot convert {frm!r} to {to!r}: unknown or mismatched units")


def all_units():
    out = []
    for cat, units in CATEGORIES.items():
        out.append(f"{cat}: {', '.join(units)}")
    out.append("temperature: C, F, K")
    return "\n".join(out)


def main(argv=None):
    ap = argparse.ArgumentParser(description="Unit converter")
    ap.add_argument("value", nargs="?", type=float)
    ap.add_argument("frm", nargs="?")
    ap.add_argument("to", nargs="?")
    ap.add_argument("--list", action="store_true", help="list supported units")
    args = ap.parse_args(argv)
    if args.list:
        print(all_units())
        return 0
    if args.value is None or args.frm is None or args.to is None:
        ap.error("value, from-unit and to-unit are required (or use --list)")
    try:
        result = convert(args.value, args.frm, args.to)
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    print(f"{args.value:g} {args.frm} = {result:g} {args.to}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
