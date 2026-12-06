# SQUISHIT: A Tiny Text Compression Lab

**Author:** Amina Anarbaeva  
**Group:** SCA-25B  
**Project:** Java String Processing, Topic 5: Lossless Text Compressor & Decompressor  
**Language:** Java

## Links

- **GitHub Repository:** https://github.com/aminoka-play/SQUISHIT
- **Presentation:** https://canva.link/0y3lqmbnbblmvj5
- **Video Demonstration:** https://youtu.be/yAdoUjuUTfA

---

## 1. Project Overview

SQUISHIT is a text compression and decompression program developed in Java.

The main goal of the project is to reduce text size by finding repeated characters and encoding them in a shorter format. The program can also decompress the encoded text and restore the original content without losing any information.

The project demonstrates how string processing, loops, conditions, methods, and file handling can be used to solve a practical programming problem.

### Design

The program is a console application with a menu. It is divided into four classes, each with one responsibility:

| Class | Responsibility |
|---|---|
| `Main` | Menu, user input and output, compression report |
| `Compressor` | Compression, decompression, validation of compressed text, savings calculation |
| `FileManager` | Reading and writing text files (UTF-8) |
| `TestRunner` | Running the test cases and comparing results |

The code is split into 21 small functions, so each step (counting a run, escaping a character, reading a count, building a report) is a separate method.

## 2. Key Features

- **Text Compression:** Compresses text using Run-Length Encoding (RLE).
- **Text Decompression:** Restores the original text from compressed data.
- **File Compression:** Reads a text file and saves its compressed version.
- **File Decompression:** Restores compressed files into their original text.
- **Digit and Escape Handling:** Handles digits and backslashes so they are not confused with character counts.
- **Multi-digit Counts:** Supports counts such as `12A` or `100A`.
- **Compression Report:** Displays original size, compressed size, and percentage of space saved.
- **Error Detection:** Detects invalid or corrupted compressed text and shows an error message instead of crashing.
- **Testing System:** Runs test cases from input and output files.
- **Statistics:** Displays the number of compression and decompression operations.

## 3. Algorithms and Data Structures

### Run-Length Encoding (RLE)

SQUISHIT uses **Run-Length Encoding**. It replaces consecutive repeated characters with a count followed by the character.

**Original text:**
```text
AAAAABBBCC
```

**Compressed text:**
```text
5A3B2C
```

- `5A` = five A characters
- `3B` = three B characters
- `2C` = two C characters

### Digit and Escape Handling

Digits are also used for counts, so digits and backslashes that belong to the text are written with a backslash (`\`) in front of them.

```text
Original:   Room 1000
Compressed: 1R2o1m1 1\13\0
```

This allows the decompressor to tell original digits from compression counts. Counts can have several digits, for example `12W` means twelve `W` characters.

### Decompression

The decompression method reads the count, finds the character (handling the escape sequence if there is one), and repeats that character the required number of times. The restored text must be exactly the same as the original.

### Data structures and concepts

- **String / StringBuilder:** used to read the text and build compressed and restored strings efficiently.
- **While loops:** process characters and count repeated sequences.
- **For loops:** repeat characters during decompression.
- **Conditional statements:** check digits, escape characters, and invalid input.
- **Arrays of files:** the test runner goes through all test files.
- **Methods:** the program is divided into small reusable parts.
- **File handling:** reading and writing text files with UTF-8.

## 4. Project Structure

```text
SquishIt/
│
├── src/
│   └── squishit/
│       ├── Main.java
│       ├── Compressor.java
│       ├── FileManager.java
│       └── TestRunner.java
│
├── tests/
│   ├── input/        (10 input files)
│   └── output/       (10 expected output files)
│
├── samples/
│   ├── story.txt
│   ├── story.sq
│   └── story_restored.txt
│
├── screenshots/
│   ├── menu.png
│   ├── compression.png
│   ├── decompression.png
│   ├── file_compression.png
│   ├── tests.png
│   └── error_handling.png
│
├── stats_output.txt
└── README.md
```

## 5. Screenshots

### Main menu
![Main menu](screenshots/menu.png)

### Text compression
![Text compression](screenshots/compression.png)

### Text decompression
![Text decompression](screenshots/decompression.png)

### File compression
![File compression](screenshots/file_compression.png)

### Test results
![Test results](screenshots/tests.png)

### Error handling (corrupted compressed text)
![Error handling](screenshots/error_handling.png)

## 6. Testing

The project includes 10 test cases. Every test has a separate input file in `tests/input` and an expected output file with the same name in `tests/output`. The test runner compresses the input, compares the result with the expected output, and checks that decompression restores the original text.

| Test | What it covers |
|---|---|
| c01_empty | empty file |
| c02_single_char | one character |
| c03_basic_runs | normal repeated characters |
| c04_no_repeats_expands | no repeats (compressed text is larger) |
| c05_digits_escaped | digits are escaped |
| c06_backslash_escaped | backslashes are escaped |
| c07_two_digit_counts | counts with two digits |
| c08_symbols_and_spaces | symbols and spaces |
| c09_cyrillic | Cyrillic text |
| c10_hundred_run | a run of 100 characters (three-digit count) |

**Test result:** 10 / 10 tests passed (see the Test results screenshot above).

## 7. Error Handling

The program checks the compressed text and shows a clear message instead of crashing.

| Compressed text | Problem | Message |
|---|---|---|
| `ABC` | letter without a count | Missing character count |
| `5A3` | incomplete data at the end | Incomplete compressed text |
| `0A` | zero count | Invalid character count |
| `1\A` | wrong escape | Invalid escape sequence |
| `3\` | backslash at the end | Incomplete escape sequence |

## 8. Compression Efficiency

The program compares the original size with the compressed size and calculates the percentage of space saved. The report is shown in the console and saved to `stats_output.txt`.

If the compressed text is larger than the original, the program displays a warning. This is important because RLE works best when the text has many consecutive repeated characters. Text without repeats (for example `abcdef` becomes `1a1b1c1d1e1f`) becomes larger.

## 9. Challenges and What I Learned

One of the main challenges was handling digits and backslashes, because they could be confused with character counts. I solved it with an escape character and by reading the count digit by digit in the decompressor.

Another challenge was detecting invalid compressed text without the program stopping unexpectedly, so the decompressor checks every step and reports the problem.

I also practiced working with files, organizing Java classes, handling exceptions, and testing the program with input and output files.

## 10. Limitations and Future Improvements

- RLE only helps when characters repeat in a row.
- Possible improvements:
  - other compression algorithms (for example Huffman coding) and a comparison between them,
  - showing the line and column of an error in a corrupted file,
  - more tests for decompression and corrupted files,
  - a graphical user interface,
  - support for larger files.

---

**Developed by Amina Anarbaeva**  
**Group: SCA-25B**  
**2026**