# Text to Number System Converter

A Java console application that converts entered text into **Binary (Base 2)**, **Octal (Base 8)**, **Decimal (Base 10)**, and **Hexadecimal (Base 16)** representations based on ASCII character values, while calculating memory size in bits/bytes and output digit counts.

## Features
- Convert text to a specific number system:
  - Binary (Base 2 | 0-1) with 8-bit formatting per character
  - Octal (Base 8 | 0-7)
  - Decimal (Base 10 | 0-9)
  - Hexadecimal (Base 16 | 0-9-A-F)
- Convert and compare all four number systems at once
- Calculate total memory size (bits and bytes) and digit count per system
- View conversion history stored dynamically in a `Vector`
- Save all conversion results to `numbers.txt`

## OOP & Java Concepts Applied
- **Abstraction:** Abstract superclass `NumberSystem` with abstract methods (`getSystemName()`, `getBase()`, `convert()`).
- **Inheritance & Polymorphism:** `BinaryNumber`, `OctalNumber`, `DecimalNumber`, and `HexNumber` extend `NumberSystem` and override its abstract methods.
- **Encapsulation:** Private `text` field validated through `setText()` and accessed via `getText()`.
- **Collections:** `Vector<NumberSystem>` inside `ConversionManager` to store conversion history.
- **Exception Handling:** `try-catch-finally` handling `NumberFormatException`, `IllegalArgumentException`, and `IOException`.
- **File I/O:** Writing formatted output to `numbers.txt` using `FileWriter` with try-with-resources.

## Project Structure
- `Number_Converter/NumberSystem.java`
- `Number_Converter/BinaryNumber.java`
- `Number_Converter/OctalNumber.java`
- `Number_Converter/DecimalNumber.java`
- `Number_Converter/HexNumber.java`
- `Number_Converter/ConversionManager.java`
- `Number_Converter/Main.java`
- `numbers.txt` (sample saved output)

## How to Run
From the root folder containing `Number_Converter`:
```bash
javac Number_Converter/*.java
java Number_Converter.Main
```
# Text to Number System Converter

A Java console application that converts entered text into **Binary (Base 2)**, **Octal (Base 8)**, **Decimal (Base 10)**, and **Hexadecimal (Base 16)** representations based on ASCII character values, while calculating memory size in bits/bytes and output digit counts.

## Features
- Convert text to a specific number system:
  - Binary (Base 2 | 0-1) with 8-bit formatting per character
  - Octal (Base 8 | 0-7)
  - Decimal (Base 10 | 0-9)
  - Hexadecimal (Base 16 | 0-9-A-F)
- Convert and compare all four number systems at once
- Calculate total memory size (bits and bytes) and digit count per system
- View conversion history stored dynamically in a `Vector`
- Save all conversion results to `numbers.txt`

## OOP & Java Concepts Applied
- **Abstraction:** Abstract superclass `NumberSystem` with abstract methods (`getSystemName()`, `getBase()`, `convert()`).
- **Inheritance & Polymorphism:** `BinaryNumber`, `OctalNumber`, `DecimalNumber`, and `HexNumber` extend `NumberSystem` and override its abstract methods.
- **Encapsulation:** Private `text` field validated through `setText()` and accessed via `getText()`.
- **Collections:** `Vector<NumberSystem>` inside `ConversionManager` to store conversion history.
- **Exception Handling:** `try-catch-finally` handling `NumberFormatException`, `IllegalArgumentException`, and `IOException`.
- **File I/O:** Writing formatted output to `numbers.txt` using `FileWriter` with try-with-resources.

## Project Structure
- `Number_Converter/NumberSystem.java`
- `Number_Converter/BinaryNumber.java`
- `Number_Converter/OctalNumber.java`
- `Number_Converter/DecimalNumber.java`
- `Number_Converter/HexNumber.java`
- `Number_Converter/ConversionManager.java`
- `Number_Converter/Main.java`
- `numbers.txt` (sample saved output)

## How to Run
From the root folder containing `Number_Converter`:
```bash
javac Number_Converter/*.java
java Number_Converter.Main
```
