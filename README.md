# Java Swing Calculator

A simple desktop calculator built with **Java Swing**. It supports basic arithmetic operations through a clean button-based GUI.

## Features

- Addition (`+`), subtraction (`-`), multiplication (`*`) and division (`/`)
- Decimal number support (`.`)
- Clear button (`C`) to reset the calculator
- Divide-by-zero handling (shows a "cannot divide by zero" message)
- Right-aligned display with a bold, easy-to-read font

## Tech Stack

- **Language:** Java
- **GUI Toolkit:** Swing (`javax.swing`) and AWT (`java.awt`)
- **Layout:** `BorderLayout` for the frame and `GridLayout` for the buttons

## Project Structure

```
.
├── calculator.java   # Main source file (UI + logic)
└── README.md
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher

Check your installation:

```bash
java -version
javac -version
```

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/<your-username>/<your-repo-name>.git
   cd <your-repo-name>
   ```

2. Compile the program:

   ```bash
   javac calculator.java
   ```

3. Run it:

   ```bash
   java calculator
   ```

A calculator window will open.

## How to Use

1. Click the digit buttons to enter the first number.
2. Click an operator (`+`, `-`, `*`, `/`).
3. Enter the second number.
4. Click `=` to see the result.
5. Click `C` to clear and start again.

## How It Works

- The display is a non-editable `JTextField`.
- When an operator is pressed, the current display value is stored in `num1` and the operator is saved.
- Pressing `=` reads the second number into `num2`, calculates the result, and shows it on the display.
- A `newNumber` flag decides whether the next digit starts a new number or is appended to the current one.

## Known Issues / Future Improvements

- The `3` button does not append when typing a multi-digit number (e.g. `13`); the `else` branch in its listener needs `display.setText(display.getText() + "3");`.
- Pressing `=` before choosing an operator falls into the division branch.
- Chained operations (e.g. `2 + 3 + 4`) are not calculated step by step.
- Pressing an operator or `=` right after a "cannot divide by zero" message can cause a number-format error.
- Digit buttons repeat the same code and could be refactored into a single loop or helper method.
- Possible additions: backspace, percentage, negative numbers (`+/-`), keyboard input.

## Contributing

Contributions are welcome! Fork the repository, create a branch, make your changes and open a pull request.

## License

This project is open source and available under the [MIT License](LICENSE).
