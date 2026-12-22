# encodetools

**Difficulty:** Beginner  
**Location:** `python/encodetools/` in this consolidation; original repository: https://github.com/fairooz-rubayet/encodetools (history preserved via `git subtree`).

Encode/decode text: base64, hex, URL-encoding, and ROT13. Python stdlib CLI.

## Learning objectives

- Encode/decode text: base64, hex, URL-encoding, and ROT13.
- Python stdlib CLI.

## Run it

```bash
cd python/encodetools
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add a quoted-printable codec next to base64/hex/URL/ROT13.
2. Add a streaming file mode instead of whole-string argv input.
3. Round-trip property test: decode(encode(x)) == x for random inputs.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
