# Basic Java Calculator

## Overview
This project is a simple in-terminal calculator that takes user input for a desired operation and number(s) and calculates the result.  
Currently supported calculations include: addition, subtraction, multiplication, division, taking the nth power of a number, taking the nth root of a number, taking the square root of a number, and taking the absolute value of a number.  
I built this as my first Java project, wanting to learn Java, especially the differences between Java and Python.

## Features
- Basic operations (add, sub, mul, div)
- Advanced operations (sqrt, nth-root, exponent, absolute value)
- Re-use of previous answers
- Command system (calculation and history)
- Calculation history tracking
- Error handling for invalid operations

## How to Run

### Requirements
- Java 21 (JDK 21)

### Compile
javac Main.java

### Run
java Main

## Project Structure
- Main - entry point
- Controller - handles logic and main flow
- Console - user input and output
- Operation - interface to define behaviour of operations
- OperationSelector - maps operation names to their implementations
- operations/ - each individual operation in their own class
- exceptions/ - custom exception types

## Example Usage
Enter Command (calculate, history): calculate
Enter Operation: mul
Enter a number: 5
Enter a number: 3
Your answer is: 15
Continue? (y/n): y

## What I Learned
- Usage of interfaces
- Modular Java design
- Handling user input safely
- Managing state

## Future Improvements
- Unit tests
- Add more operations
- Add GUI
- Improve error handling

## License
This project is licensed under the MIT License.
