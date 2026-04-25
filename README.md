# Arithmetic Expression Evaluator

This project is a Java program that converts arithmetic expressions from infix notation to postfix notation and then evaluates the final result.

## Project Idea

The main idea of this project is to practice using data structures such as stacks and queues. The user enters an infix expression, and the program checks if it is valid. Then, it converts the expression to postfix form and evaluates the result.

## Features

- Reads an infix expression from the user
- Validates the expression
- Converts infix to postfix
- Evaluates postfix expressions
- Supports +, -, *, /, and ^
- Supports parentheses
- Handles invalid expressions
- Tests performance using different input sizes

## Data Structures Used

- Stack: used to store operators and evaluate postfix expressions
- Queue: used to store the postfix expression
- ArrayList: used to store tokens
- StringBuilder: used to generate long expressions for performance testing

## Classes

- Main.java: runs the program and handles user input
- ExpressionEvaluator.java: contains the main methods for validation, conversion, and evaluation
- PerformanceTest.java: measures the performance of the program

## How to Run

Compile the files:

javac Main.java ExpressionEvaluator.java PerformanceTest.java

Run the main program:

java Main

Example input:

5 + 3 * 2

Example output:

Infix Expression: 5 + 3 * 2  
Postfix Expression: 5 3 2 * +  
Result: 11.0

## Performance Test

To run the performance test:

java PerformanceTest
