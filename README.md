# student-projects

A consolidated collection of small, self-contained beginner projects in
Python and Java, imported from their original standalone repositories
with history preserved (`git subtree`, one import commit per project).

**Status:** local consolidation proposal. The original repositories are
untouched; nothing here has been pushed. Publication requires the
maintainer's approval (see the migration report in the portfolio overhaul).

## Layout

```
python/<project>/   # stdlib-only Python CLI tools (each with tests)
java/<project>/     # dependency-free Java tools (src/*.java + tests/TestMain.java)
```

Every project keeps its own README, LICENSE (MIT), tests, and a
`LEARNING.md` with objectives, run instructions, difficulty, and exercises.

## Python projects

| Project | What it does | Difficulty |
|---|---|---|
| [csv2json](python/csv2json) | Convert CSV files to JSON (and back) with header mapping. Python stdlib CLI. | Beginner |
| [csvprofiler](python/csvprofiler) | Profile CSV files: column types, missing values, numeric stats, top values. Python stdlib CLI. | Beginner |
| [dicekit](python/dicekit) | Roll dice with standard notation (e.g. 2d6+3), stats, and reproducible seeds. Python stdlib. | Beginner |
| [encodetools](python/encodetools) | Encode/decode text: base64, hex, URL-encoding, and ROT13. Python stdlib CLI. | Beginner |
| [expense-split](python/expense-split) | Split group expenses and compute who owes whom with minimal settlements. Python stdlib. | Beginner |
| [fileorganizer](python/fileorganizer) | Organize files in a directory into folders by extension/type (dry-run supported). Python stdlib. | Beginner |
| [gitstats](python/gitstats) | Summarize a local git repository: commits, authors, and recent activity. Python stdlib CLI. | Beginner |
| [habittracker](python/habittracker) | Track daily habits with streaks and completion history from a local JSON file. Python stdlib CLI. | Beginner |
| [hashchain-ledger](python/hashchain-ledger) | Tamper-evident append-only ledger using a SHA-256 hash chain. Python stdlib. | Beginner |
| [ipcalc](python/ipcalc) | IPv4 subnet calculator: network, broadcast, host range, and CIDR math. Python stdlib. | Beginner |
| [jsondiff](python/jsondiff) | Structural JSON diff tool with CI exit-code mode. Python stdlib CLI. | Beginner |
| [jsonflatten](python/jsonflatten) | Flatten nested JSON to dot-notation keys and unflatten back. Python stdlib CLI. | Beginner |
| [mdlint](python/mdlint) | Lint Markdown files for common issues (heading levels, trailing spaces, long lines, missing newline). Python stdlib. | Beginner |
| [passwordgen](python/passwordgen) | Generate secure random passwords with configurable length and character sets. Python stdlib. | Beginner |
| [pomodoro-cli](python/pomodoro-cli) | Terminal Pomodoro timer with a testable state-machine engine and persistent stats. Python. | Beginner-intermediate |
| [portcheck](python/portcheck) | Concurrent TCP port scanner with banner grabbing. Python stdlib, authorised hosts only. | Beginner |
| [primekit](python/primekit) | Prime-number toolkit: primality test, sieve, factorization, and next/prev prime. Python stdlib. | Beginner |
| [stopwatch](python/stopwatch) | Simple terminal stopwatch/timer with lap support and a testable core. Python stdlib. | Beginner |
| [timediff](python/timediff) | Compute the difference between dates/times and convert across time zones. Python stdlib CLI. | Beginner |
| [unitconvert](python/unitconvert) | Convert between length, mass, temperature, and data-size units from the command line. Pure Python stdlib. | Beginner |

## Java projects

| Project | What it does | Difficulty |
|---|---|---|
| [bank-ledger](java/bank-ledger) | Java bank account core: integer-cents balances, atomic transfers, transaction statements. | Beginner |
| [bmi-calculator](java/bmi-calculator) | BMI/BMR calculator with category and healthy-weight range. Pure Java, no dependencies. | Beginner |
| [caesar-cipher](java/caesar-cipher) | Caesar cipher CLI: encrypt/decrypt text with a configurable shift. Pure Java, no dependencies. | Beginner |
| [colorconvert](java/colorconvert) | Color conversions (RGB/hex/HSL) plus WCAG relative luminance and contrast ratio. Pure Java. | Beginner |
| [expression-eval](java/expression-eval) | Safe arithmetic expression evaluator (shunting-yard) supporting + - * / % ^ and parentheses. Pure Java. | Beginner |
| [gradescope](java/gradescope) | Java weighted grade book with letter grades and what-if needed-score calculator. | Beginner-intermediate |
| [inventory-system](java/inventory-system) | Stock inventory core: products, receive/ship, low-stock alerts, and valuation. Pure Java. | Beginner |
| [library-system](java/library-system) | Library circulation core: catalog, members, loans (14-day), and late-fine calculation. Pure Java. | Beginner |
| [loanamortizer](java/loanamortizer) | Loan amortization calculator: monthly payment, full schedule, and extra-payment savings. Pure Java. | Beginner |
| [lru-cache](java/lru-cache) | Fixed-capacity LRU cache backed by an access-ordered LinkedHashMap. Pure Java. | Beginner |
| [matrixops](java/matrixops) | Dense matrix operations: add, multiply, transpose, and determinant. Pure Java, no dependencies. | Beginner |
| [quizengine](java/quizengine) | Sequential quiz engine with scoring, grading, and optional seeded shuffle. Pure Java. | Beginner |
| [roman-numerals](java/roman-numerals) | Strict Roman numeral <-> integer converter (1..3999) with canonical validation. Pure Java. | Beginner |
| [sudokusolver](java/sudokusolver) | Sudoku solver and puzzle generator using backtracking. Pure Java, no dependencies. | Beginner |
| [taskboard](java/taskboard) | Kanban-style task board core with columns, WIP limits, and card moves. Pure Java. | Beginner |
| [taskqueue](java/taskqueue) | Java priority task queue with FIFO tie-breaking, bounded retries and dead letters. | Beginner |
| [textsearch](java/textsearch) | Tiny inverted-index text search: term-frequency ranking over in-memory documents. Pure Java. | Beginner |
| [tictactoe](java/tictactoe) | Tic-tac-toe engine with an unbeatable minimax AI. Pure Java, no dependencies. | Beginner |
| [urlshortener](java/urlshortener) | Java URL shortener: base-62 codes, TTL expiry, click stats, JDK HTTP server front-end. | Beginner-intermediate |
| [wordfreq](java/wordfreq) | Java text analyzer: word frequencies, readability (Flesch), average word length. | Beginner |

Difficulty is a rough size heuristic from the original repository
(source lines of code: <=150 Beginner, <=400 Beginner-intermediate,
above Intermediate) — treat it as a starting suggestion, not a grade.

## Running everything

```bash
# Python (20 projects)
for d in python/*/; do (cd "$d" && python -m pytest -q) || exit 1; done

# Java (20 projects, JDK 21)
for d in java/*/; do (cd "$d" && mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain) || exit 1; done
```

CI (`.github/workflows/ci.yml`) runs exactly these loops.

## Notes on the import

- Imports were made with `git subtree add` from complete clones, so each
  project's commit history is preserved inside its subfolder.
- Per-project `.github/workflows` files came along with the imports; they
  are inert in subdirectories. The root workflow above is authoritative.
- The `portcheck` test carries a follow-up fix commit on top of its import
  (see git log): the standalone branch `fix/flaky-closed-port-test` in the
  original repository contains the same change.
- Original standalone repositories will be archived (not deleted) only
  after approval, per the portfolio migration plan.
