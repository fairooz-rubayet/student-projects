# colorconvert

**Difficulty:** Beginner  
**Location:** `java/colorconvert/` in this consolidation; original repository: https://github.com/fairooz-rubayet/colorconvert (history preserved via `git subtree`).

Color conversions (RGB/hex/HSL) plus WCAG relative luminance and contrast ratio. Pure Java.

## Learning objectives

- Color conversions (RGB/hex/HSL) plus WCAG relative luminance and contrast ratio.
- Pure Java.

## Run it

```bash
cd java/colorconvert
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add CMYK conversion.
2. Report WCAG AA/AAA pass levels in the CLI output.
3. Accept `#RRGGBBAA` hex with alpha.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
