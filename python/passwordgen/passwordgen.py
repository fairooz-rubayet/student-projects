#!/usr/bin/env python3
"""passwordgen, cryptographically secure password & passphrase generator.

Uses the `secrets` module (CSPRNG). Guarantees at least one character from
every enabled class, and reports the Shannon entropy of the result.

Usage:
    python passwordgen.py --length 20
    python passwordgen.py --length 12 --no-symbols
    python passwordgen.py --passphrase --words 5
Stdlib only.
"""
import argparse, math, secrets, string, sys

LETTERS = string.ascii_letters
SYMBOLS = "-_!@#$%&*+=?"

WORDS = ("amber basin breeze cinder cobalt comet copper canyon drift ember "
         "falcon fern flint garnet glen harbor hazel heron juniper kestrel "
         "lagoon laurel linden maple marble meadow mesa misty mocha north "
         "onyx orchard pebble pine quartz quill raven ridge river rowan "
         "sable sage sandstone sequoia slate solar spruce stone summit "
         "tamarack tide timber topaz tundra umber vale velvet violet "
         "walnut willow winter zephyr zinc").split()


def generate(length=16, use_symbols=True, use_digits=True, upper=True):
    if length < 4:
        raise ValueError("length must be at least 4")
    classes = [string.ascii_lowercase]
    if upper:
        classes.append(string.ascii_uppercase)
    if use_digits:
        classes.append(string.digits)
    if use_symbols:
        classes.append(SYMBOLS)
    pool = "".join(classes)
    chars = [secrets.choice(c) for c in classes]
    chars += [secrets.choice(pool) for _ in range(length - len(chars))]
    secrets.SystemRandom().shuffle(chars)
    return "".join(chars), pool


def generate_passphrase(words=4, separator="-"):
    if words < 2:
        raise ValueError("passphrase needs at least 2 words")
    return separator.join(secrets.choice(WORDS) for _ in range(words))


def entropy_bits(length, pool_size):
    return length * math.log2(pool_size)


def main(argv=None):
    ap = argparse.ArgumentParser(description="Secure password generator")
    ap.add_argument("--length", type=int, default=16)
    ap.add_argument("--no-symbols", action="store_true")
    ap.add_argument("--no-digits", action="store_true")
    ap.add_argument("--no-upper", action="store_true")
    ap.add_argument("--passphrase", action="store_true")
    ap.add_argument("--words", type=int, default=4)
    args = ap.parse_args(argv)
    try:
        if args.passphrase:
            print(generate_passphrase(args.words))
        else:
            pwd, pool = generate(args.length, not args.no_symbols,
                                 not args.no_digits, not args.no_upper)
            print(pwd)
            print(f"entropy: ~{entropy_bits(len(pwd), len(pool)):.1f} bits", file=sys.stderr)
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    return 0


if __name__ == "__main__":
    sys.exit(main())
