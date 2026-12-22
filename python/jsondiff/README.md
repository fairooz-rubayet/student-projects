# jsondiff

Structural diff for two JSON documents, nested objects/arrays, added /
removed / changed / type-changed paths, in human or machine-readable form.
Pure Python 3 standard library.

## Usage

```bash
python jsondiff.py old.json new.json
python jsondiff.py old.json new.json --json
python jsondiff.py old.json new.json --exit-code   # CI: exit 1 on any difference
```

## Example output

```
~ $.x: 1 -> 2
- $.gone = true
+ $.y.new = 3
type $[1]: "a" (str) -> 2 (int)
```

## Tests

```bash
python -m unittest discover -s tests -v
```

## License

MIT, see LICENSE.
