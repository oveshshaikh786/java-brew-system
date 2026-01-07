# Java Brew System ☕

A command-line coffee shop management system built in Java that simulates ordering and preparing different types of coffee drinks.

## Features

- **Interactive Menu System**: Choose between Espresso and Latte with customizable options
- **Object-Oriented Design**: Implements inheritance with a base `Coffee` class and specialized `Espresso` and `Latte` subclasses
- **Robust Exception Handling**: 
  - Validates roast types (light, medium, dark)
  - Handles invalid milk types
  - Manages arithmetic exceptions for serving calculations
- **Customization Options**:
  - Coffee roast selection
  - Milk type choices (whole, skim, almond, oat)
  - Syrup flavor options (vanilla, caramel, hazelnut)
  - Multiple serving sizes

## Project Structure
```
├── Coffee.java          # Base class for all coffee types
├── Espresso.java        # Espresso-specific implementation
├── Latte.java          # Latte-specific implementation
└── CoffeeMachine.java  # Main CLI interface
```

## Concepts Demonstrated

- **Inheritance**: Espresso and Latte extend the Coffee base class
- **Exception Handling**: Custom exceptions for invalid inputs
- **Encapsulation**: Private attributes with controlled access
- **User Input Validation**: Comprehensive error checking and recovery

## How to Run

1. Clone the repository
2. Compile: `javac CoffeeMachine.java`
3. Run: `java CoffeeMachine`
4. Follow the interactive prompts

## Learning Objectives

This project was built to practice:
- Java exception handling (checked vs unchecked exceptions)
- Try-catch-finally blocks
- Inheritance and polymorphism
- Input validation and user experience design
```

---

## **Alternative Short Descriptions:**

**Option 1 (Technical):**
```
Interactive Java CLI application demonstrating OOP inheritance, exception handling, and input validation through a coffee shop ordering system.
```

**Option 2 (Simple):**
```
Java coffee shop simulator with custom drinks, exception handling, and interactive ordering system.
```

**Option 3 (Learning-focused):**
```
Java practice project exploring exception handling, inheritance, and CLI design through a coffee ordering application.


### Screenshot Console output Example
![java-brew-system](/Demo.png)
