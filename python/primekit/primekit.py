#!/usr/bin/env python3
"""primekit, small prime-number toolkit.

Sieve of Eratosthenes, deterministic Miller-Rabin primality for 64-bit
integers, prime factorisation, and nth-prime lookup.

Usage:
    python primekit.py nth 100
    python primekit.py factors 360
    python primekit.py isprime 104729
Stdlib only.
"""
import argparse, sys


def sieve(limit):
    if limit < 2:
        return []
    flags = bytearray(b"\x01") * (limit + 1)
    flags[0:2] = b"\x00\x00"
    for i in range(2, int(limit ** 0.5) + 1):
        if flags[i]:
            step = i
            start = i * i
            flags[start:limit + 1:step] = b"\x00" * ((limit - start) // step + 1)
    return [i for i, is_p in enumerate(flags) if is_p]


def is_prime(n):
    if n < 2:
        return False
    small = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37]
    for p in small:
        if n % p == 0:
            return n == p
    d = n - 1
    r = 0
    while d % 2 == 0:
        d //= 2
        r += 1
    # Deterministic Miller-Rabin bases for n < 2^64.
    for a in [2, 325, 93775, 28178, 450775, 9780504, 1795265022]:
        if a % n == 0:
            continue
        x = pow(a, d, n)
        if x in (1, n - 1):
            continue
        for _ in range(r - 1):
            x = x * x % n
            if x == n - 1:
                break
        else:
            return False
    return True


def factorize(n):
    if n < 1:
        raise ValueError("factorize needs a positive integer")
    out = {}
    d = 2
    while d * d <= n:
        while n % d == 0:
            out[d] = out.get(d, 0) + 1
            n //= d
        d += 1 if d == 2 else 2
    if n > 1:
        out[n] = out.get(n, 0) + 1
    return out


def nth_prime(n):
    if n < 1:
        raise ValueError("n must be >= 1")
    # Rosser bound for n >= 6; small cases get a safe floor.
    limit = 15 if n < 6 else int(n * (max(2.0, __import__("math").log(n) + __import__("math").log(__import__("math").log(n)))) * 1.2) + 10
    primes = sieve(limit)
    while len(primes) < n:
        limit *= 2
        primes = sieve(limit)
    return primes[n - 1]


def main(argv=None):
    ap = argparse.ArgumentParser(description="Prime toolkit")
    sub = ap.add_subparsers(dest="cmd", required=True)
    sub.add_parser("nth").add_argument("n", type=int)
    sub.add_parser("factors").add_argument("n", type=int)
    p = sub.add_parser("isprime"); p.add_argument("n", type=int)
    args = ap.parse_args(argv)
    if args.cmd == "nth":
        print(nth_prime(args.n))
    elif args.cmd == "factors":
        print(factorize(args.n))
    else:
        print(str(is_prime(args.n)).lower())
    return 0


if __name__ == "__main__":
    sys.exit(main())
