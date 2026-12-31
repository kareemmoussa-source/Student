# Decimal to binary in Java

A small command-line exercise in bit manipulation. Enter a decimal integer from **0 to 127** to see its eight-bit representation, grouped into two nibbles.

## Run with JDK 11 or later

```sh
javac *.java
java BinaryFormatPos 42
# 42 = 0b0010_1010
java BinaryFormatTest
```

| Input | Output |
| --- | --- |
| 0 | `0b0000_0000` |
| 15 | `0b0000_1111` |
| 16 | `0b0001_0000` |
| 127 | `0b0111_1111` |

[BinaryFormatPos.java](BinaryFormatPos.java) reads bits from position 7 down to 0 using a right shift and a one-bit mask. The leading bit stays zero over the exercise's range. Missing arguments, malformed input and out-of-range values produce a usage message and exit code 1.

[BinaryFormatTest.java](BinaryFormatTest.java) checks all 128 valid values against Java's built-in conversion and exercises four out-of-range cases. No external dependencies.

## Command-line contract

| Arguments | Exit status | Output |
| --- | --- | --- |
| `42` | 0 | Formatted value on standard output |
| Missing or extra arguments | 1 | Usage on standard error |
| Non-integer, overflow or value outside 0–127 | 1 | Usage on standard error |

The test launches seven separate JVMs to verify the exit status and both output streams. This catches errors that a direct call to `format()` cannot detect.
