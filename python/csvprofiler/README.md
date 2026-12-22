# csvprofiler

Profile a CSV file in one command: inferred column types, missing-value and
unique counts, numeric statistics (min/max/mean/median), top values for text
columns, and duplicate-row detection. Pure Python 3 standard library.

## Usage

```bash
python csvprofiler.py data.csv
python csvprofiler.py data.csv --top 10 --json profile.json
```

## Example output

```
rows: 3  duplicate_rows: 1
a: type=integer missing=0 unique=3 min=1 max=3 mean=2.000 median=2
b: type=number missing=1 unique=2 min=2.5 max=4.5 mean=3.500 median=3.5
name: type=string missing=0 unique=2 top='x'x2, 'y'x1
```

## Tests

```bash
python -m unittest discover -s tests -v
```

## License

MIT, see LICENSE.
