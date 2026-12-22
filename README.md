# Multithreaded Word-Frequency Analyzer

## Overview

The Multithreaded Word-Frequency Analyzer is a Java-based project that compares single-threaded and multithreaded processing to analyze word frequencies across five public-domain books from Project Gutenberg.

The application demonstrates how Java multithreading can be used to process multiple files concurrently and evaluates the performance difference between both approaches.

## Technologies Used

- Java 21
- ExecutorService
- Callable and Future
- HashMap
- JUnit 5
- Google Colab
- CSV

## Features

- Processes five public-domain books.
- Counts word frequencies across multiple text files.
- Ignores uppercase and lowercase differences.
- Ignores punctuation.
- Implements single-threaded processing.
- Implements multithreaded processing using ExecutorService.
- Measures execution time using System.nanoTime().
- Executes performance benchmarks three times.
- Displays the top 20 most frequent words.
- Exports word frequencies to a CSV file.
- Includes JUnit test cases.

## Project Structure

```text
MultithreadedWordAnalyzer/
│
├── books/
│   ├── alice.txt
│   ├── pride.txt
│   ├── frankenstein.txt
│   ├── sherlock.txt
│   └── dracula.txt
│
├── src/
│   ├── WordCounter.java
│   ├── SingleThreadAnalyzer.java
│   ├── MultiThreadAnalyzer.java
│   ├── CompareAnalyzer.java
│   ├── Benchmark.java
│   ├── TopWords.java
│   └── ResultsExporter.java
│
├── tests/
│   └── WordCounterTest.java
│
├── results/
│   └── top20_words.csv
│
└── README.md
```

## Performance Comparison

Both implementations are executed three times using System.nanoTime().

| Run | Single-threaded | Multithreaded |
|---|---|---|
| Run 1 | Add result | Add result |
| Run 2 | Add result | Add result |
| Run 3 | Add result | Add result |
| Average | Add result | Add result |

**Speed-up:** Add measured result.

## Why Speed-up Is Not Exactly 5x

Although five files are processed using five separate tasks, multithreading does not guarantee a fivefold performance improvement.

Some factors affecting performance include:

- Thread creation and management overhead.
- CPU core availability.
- File reading and disk I/O operations.
- Task scheduling.
- Result merging overhead.

The actual speed-up depends on the available hardware and workload.

## Top 20 Word Frequencies

The application identifies the 20 most frequently occurring words across all five books and exports them into `results/top20_words.csv`.

## JUnit Testing

Three test cases were implemented:

1. Word frequency counting.
2. Case-insensitive counting and punctuation handling.
3. Empty file handling.

**Test Results:** 3 tests passed successfully.

## Public-Domain Books

The project uses books from Project Gutenberg:

- Alice's Adventures in Wonderland – Lewis Carroll
- Pride and Prejudice – Jane Austen
- Frankenstein – Mary Shelley
- The Adventures of Sherlock Holmes – Arthur Conan Doyle
- Dracula – Bram Stoker

## Author

**T. Nandhini**
