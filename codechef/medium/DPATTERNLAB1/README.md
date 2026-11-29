# DPATTERNLAB1

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Calculator System - Operation Subclasses

A calculator system already contains a common abstract `Calculator` type and a main program that requests calculator operations through `CalculatorFactory`.

Apply the  **Factory Design Pattern**  to a calculator application so that arithmetic operation objects are created through a factory instead of directly by the main program.

Your task is to complete the missing operation classes and factory logic.

The system must support:

- Addition
- Subtraction
- Multiplication
- Division

Each operation must provide its own implementation of:

```
int calculate(int a, int b)

```

The factory must return the appropriate `Calculator` implementation for the requested operation.

The main application is already provided and must work without directly creating concrete operation objects.

 **Files You Need to Complete** 

- Addition.java Implement the addition operation.
- Subtraction.java Implement the subtraction operation.
- Multiplication.java Implement the multiplication operation.
- Division.java
- Implement integer division.
- Division-by-zero handling is not required.
- CalculatorFactory.java
- Complete the factory so that it creates the correct calculator object for the requested operation.
- The factory must support: ADD SUBTRACT MULTIPLY DIVIDE
- Operation names should be handled case-insensitively.
- For invalid or missing operations, throw IllegalArgumentException.

 **Expected Output** 

```
The result of addition is 7
The result of subtraction is 3
The result of multiplication is 10
The result of division is 2

```

 **Goal** 
After completing the project, the application should obtain arithmetic-operation objects through `CalculatorFactory` while keeping object-creation logic separate from the main application.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:14:10.740Z  

```cpp
This is the Factory Pattern.
It centralizes object creation logic in one place, so the main program doesn’t need to worry about which class to instantiate.
It improves code organization, reusability, and separation of concerns.
```

---

[View on CodeChef](https://www.codechef.com/problems/DPATTERNLAB1)