# Flesch Text Analyzer (Java)

A small Java project that computes the **Flesch Readability Score** for text using:

```
Flesch = 206.835 - 1.015 * (words / sentences) - 84.6 * (syllables / words)
```

This includes:
- `Document` (abstract): shared helpers and `getFleschScore()`.
- `BasicDocument`: counts words/sentences/syllables on demand.
- `EfficientDocument`: pre-computes counts on construction.
- `Main`: quick CLI to compute a Flesch score for a file or a string.
- `DocumentBenchmark`: optional micro-benchmark vs. large texts.

## Build & Run (no Maven/Gradle required)

```bash
# From project root
javac -d out $(find src -name "*.java")

# Example 1: analyze a string
java -cp out com.textanalyzer.Main --text "This is a test. How readable is this sentence?"

# Example 2: analyze a file
java -cp out com.textanalyzer.Main --file samples/alice-ch1.txt
```

## Notes

- Sentence tokens are split by `[.!?]` (standard assignment convention).
- Word tokens are contiguous alphabetic characters: `[A-Za-z]+`.
- Syllable rules (standard MOOC-style):
  1. A run of adjacent vowels (aeiouy) counts as **one** syllable.
  2. A trailing 'e' is **silent** (does not count) **unless** the word has no other syllables.
  3. Minimum 1 syllable per word.

These match the common course assignment for `Document.java / BasicDocument.java`.

## Project Tree

```
flesch-text-analyzer/
├─ src/com/textanalyzer/Document.java
├─ src/com/textanalyzer/BasicDocument.java
├─ src/com/textanalyzer/EfficientDocument.java
├─ src/com/textanalyzer/Main.java
├─ src/com/textanalyzer/DocumentBenchmark.java
└─ samples/alice-ch1.txt  (tiny sample, optional)
```

