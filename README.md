# Simple Calculator GUI (Java Swing)

## Overview
A beginner-friendly desktop calculator made using Java Swing. It supports basic arithmetic and simple number controls.

## Features
- Addition, subtraction, multiplication and division
- Decimal values
- Percentage
- Positive/negative toggle
- Clear and backspace
- Division-by-zero handling

## Requirements
- JDK 8 or newer
- Windows, Linux, or macOS

## Run from terminal
Open a terminal in this folder:

```bash
javac CalculatorApp.java
java CalculatorApp
```

On Windows Command Prompt, the same commands work if Java is installed and `javac` is on PATH.

## How to use
1. Click number buttons to enter a number.
2. Select an operation (+, −, ×, ÷).
3. Enter the second number.
4. Click `=` to see the result.
5. Use `C` to clear, `⌫` to delete the last digit, `%` for percentage, or `±` to change sign.

## OOP concepts used
- Class and object: `CalculatorApp` is a class; its window is an object.
- Encapsulation: calculator state is stored in private fields.
- Inheritance: `CalculatorApp` extends `JFrame`.
- Event handling: `ActionListener` handles button clicks.

## Project structure
```
Simple_Calculator_GUI/
├── CalculatorApp.java
├── README.md
├── Output_Screenshot.png
└── Output.pdf
```

## Note
The included screenshot is a sample visual preview of the application's interface. Run the Java program to see the actual live GUI.
