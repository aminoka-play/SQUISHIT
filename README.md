# SQUISHIT: A Tiny Text Compression Lab

**Author:** Amina Anarbaeva  
**Group:** SCA-25B  
**Project:** String Processing Project  
**Language:** Java

## 1. Project Overview

SQUISHIT is a simple text compression and decompression program developed in Java.

The main goal of this project is to reduce text size by identifying repeated characters and encoding them in a shorter format. The program can also decompress the encoded text and restore the original content without losing information.

This project demonstrates how string processing, loops, conditions, methods, and file handling can be used to solve a practical programming problem.

## 2. Key Features

- **Text Compression:** Compresses text using Run-Length Encoding (RLE).
- **Text Decompression:** Restores the original text from compressed data.
- **File Compression:** Reads a text file and saves its compressed version.
- **File Decompression:** Restores compressed files into their original text.
- **Digit and Escape Handling:** Handles digits and backslashes so they are not confused with character counts.
- **Multi-digit Counts:** Supports sequences with counts such as `12A`.
- **Compression Report:** Displays original size, compressed size, and percentage of space saved.
- **Error Detection:** Detects invalid or corrupted compressed text and displays an error message.
- **Testing System:** Runs multiple test cases to check compression and decompression.
- **Statistics:** Displays the number of compression and decompression operations.

## 3. How the Compression Algorithm Works

SQUISHIT uses **Run-Length Encoding (RLE)**.

RLE is a compression algorithm that replaces consecutive repeated characters with a count followed by the character.

For example:

**Original text:**
```text
AAAAABBBCC
```

**Compressed text:**
```text
5A3B2C
```

This means:
- `5A` = five A characters
- `3B` = three B characters
- `2C` = two C characters

### Digit and Escape Handling

Digits and backslashes need special handling because digits are also used to represent character counts.

The program uses a backslash (`\`) as an escape character.

For example:

```text
Original: Room 1000
Compressed: 1R2o1m1 1\13\0
```

This allows the decompressor to distinguish original digits from compression counts.

The algorithm also supports multi-digit counts, for example:

```text
12W
```

This represents twelve consecutive W characters.

### Decompression

The decompression method reads the count, identifies the character, and repeats that character the required number of times.

The restored text must be exactly the same as the original text.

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
│   ├── input/
│   └── output/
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

## 5. Classes and Their Responsibilities

### Main.java
Contains the main menu and controls the program. It allows users to choose different operations, enter text, compress and decompress files, view reports, and run tests.

### Compressor.java
Contains the main compression and decompression algorithms. It also calculates compression savings, checks text equality, and counts repeated characters.

### FileManager.java
Handles reading from and writing to files. It uses UTF-8 encoding to preserve text correctly.

### TestRunner.java
Runs test cases by comparing actual compression results with expected output files. It also checks whether decompression restores the original text.

## 6. Algorithms and Data Structures

The project uses the following programming concepts:

- **Run-Length Encoding (RLE):** Used to compress consecutive repeated characters.
- **StringBuilder:** Used to build compressed and restored strings efficiently.
- **While loops:** Used to process characters and count repeated sequences.
- **For loops:** Used to restore repeated characters during decompression.
- **Conditional statements:** Used to check digits, escape characters, and invalid input.
- **Methods:** Used to divide the program into smaller and reusable parts.
- **File handling:** Used to read and write text files.

## 7. Testing

The project includes separate input and expected output files in the `tests` directory.

The test runner checks:
- Whether compression produces the expected result.
- Whether decompression restores the original text.
- Whether the program handles different text inputs correctly.

The test cases cover repeated characters, ordinary text, digits, special characters, and other input situations.

**Test result:** 10/10 tests passed.

## 8. Error Handling

The program checks compressed text for invalid formats.

Examples of invalid input include:
- `ABC` - missing character count.
- `5A3` - incomplete compressed data.
- `0A` - invalid character count.

Instead of stopping unexpectedly, the program displays an understandable error message.

## 9. Compression Efficiency

The program compares the original text size with the compressed text size.

It calculates the percentage of space saved.

If the compressed text is larger than the original text, the program displays a warning.

This is important because RLE is most effective when the text contains consecutive repeated characters. Text without repeated sequences may become larger after compression.

## 10. Screenshots

Screenshots demonstrating the program's functionality are available in the `screenshots` folder.

| Screenshot | Description |
|---|---|
| menu.png | Main program menu |
| compression.png | Text compression example |
| decompression.png | Text decompression example |
| file_compression.png | File compression example |
| tests.png | Test results |
| error_handling.png | Invalid input handling |

## 11. Challenges and What I Learned

While developing this project, I learned how to process strings character by character, identify repeated sequences, and build a compression algorithm.

One of the main challenges was handling digits and backslashes because they could be confused with character counts. I solved this by introducing an escape character.

I also practiced working with files, organizing Java classes, handling exceptions, and testing program functionality.

This project helped me improve my understanding of Java methods, loops, conditions, strings, and file handling.

## 12. Limitations and Future Improvements

Possible future improvements include:
- Supporting additional compression algorithms.
- Improving the compression format.
- Adding a graphical user interface.
- Providing more detailed compression statistics.
- Supporting larger files and additional file formats.

## 13. Project Links

- **GitHub Repository:** https://github.com/aminoka-play/SQUISHIT
- **Presentation:** [Add your presentation link here]
- **Video Demonstration:** [Add your video link here]

---

**Developed by Amina Anarbaeva**  
**Group: SCA-25B**  
**2026**