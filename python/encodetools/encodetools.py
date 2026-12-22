#!/usr/bin/env python3
"""encodetools, encode/decode text in common formats from the CLI.

Formats: base64, base32, hex, url (percent-encoding), rot13, binary.
Text is UTF-8. Use "-" to read input from stdin.

Usage:
    python encodetools.py encode base64 "hello"
    python encodetools.py decode hex 68656c6c6f
Stdlib only.
"""
import argparse, base64, binascii, codecs, sys, urllib.parse

FORMATS = ("base64", "base32", "hex", "url", "rot13", "binary")


def encode(text, fmt):
    raw = text.encode("utf-8")
    if fmt == "base64":
        return base64.b64encode(raw).decode("ascii")
    if fmt == "base32":
        return base64.b32encode(raw).decode("ascii")
    if fmt == "hex":
        return raw.hex()
    if fmt == "url":
        return urllib.parse.quote(text, safe="")
    if fmt == "rot13":
        return codecs.encode(text, "rot_13")
    if fmt == "binary":
        return " ".join(format(b, "08b") for b in raw)
    raise ValueError(f"unknown format: {fmt}")


def decode(text, fmt):
    t = text.strip()
    try:
        if fmt == "base64":
            return base64.b64decode(t, validate=True).decode("utf-8")
        if fmt == "base32":
            return base64.b32decode(t).decode("utf-8")
        if fmt == "hex":
            return bytes.fromhex(t).decode("utf-8")
        if fmt == "url":
            return urllib.parse.unquote(t)
        if fmt == "rot13":
            return codecs.encode(t, "rot_13")
        if fmt == "binary":
            bits = t.replace(" ", "")
            if not bits or any(c not in "01" for c in bits) or len(bits) % 8:
                raise ValueError("binary input must be groups of 8 bits (0/1)")
            return bytes(int(bits[i:i + 8], 2) for i in range(0, len(bits), 8)).decode("utf-8")
    except (binascii.Error, UnicodeDecodeError, ValueError) as e:
        raise ValueError(f"invalid {fmt} input: {e}") from e
    raise ValueError(f"unknown format: {fmt}")


def main(argv=None):
    ap = argparse.ArgumentParser(description="Text encoder/decoder")
    ap.add_argument("action", choices=["encode", "decode"])
    ap.add_argument("format", choices=FORMATS)
    ap.add_argument("text", help="text to convert, or - for stdin")
    args = ap.parse_args(argv)
    text = sys.stdin.read() if args.text == "-" else args.text
    try:
        out = encode(text, args.format) if args.action == "encode" else decode(text, args.format)
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    print(out)
    return 0


if __name__ == "__main__":
    sys.exit(main())
