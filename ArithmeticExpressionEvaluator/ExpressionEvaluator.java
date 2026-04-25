import java.util.*;

public class ExpressionEvaluator {

    // =========================
    // Operation 1: Infix -> Postfix
    // =========================
    public static Queue<String> infixToPostfix(String expression) {
        Stack<String> operators = new Stack<>();   // store operators
        Queue<String> postfix = new LinkedList<>(); // output result

        List<String> tokens = tokenize(expression); // split expression

        for (String token : tokens) {

            if (isNumber(token)) {
                postfix.add(token); // numbers go directly to output

            } else if (token.equals("(")) {
                operators.push(token); // push left bracket

            } else if (token.equals(")")) {
                // pop until matching "("
                while (!operators.isEmpty() && !operators.peek().equals("(")) {
                    postfix.add(operators.pop());
                }
                operators.pop(); // remove "("

            } else if (isOperator(token)) {
                // handle precedence and associativity
                while (!operators.isEmpty()
                        && !operators.peek().equals("(")
                        && (
                        precedence(operators.peek()) > precedence(token)
                                || (precedence(operators.peek()) == precedence(token)
                                && !token.equals("^")) // ^ is right-associative
                )) {
                    postfix.add(operators.pop());
                }
                operators.push(token);
            }
        }

        // pop remaining operators
        while (!operators.isEmpty()) {
            postfix.add(operators.pop());
        }

        return postfix;
    }

    // =========================
    // Operation 2: Evaluate Postfix
    // =========================
    public static double evaluatePostfix(Queue<String> postfix) {
        Stack<Double> values = new Stack<>(); // store operands

        while (!postfix.isEmpty()) {
            String token = postfix.poll();

            if (isNumber(token)) {
                values.push(Double.parseDouble(token)); // push number

            } else if (isOperator(token)) {

                // ensure enough operands
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double b = values.pop();
                double a = values.pop();
                double result = 0;

                switch (token) {
                    case "+":
                        result = a + b;
                        break;

                    case "-":
                        result = a - b;
                        break;

                    case "*":
                        result = a * b;
                        break;

                    case "/":
                        if (b == 0) {
                            throw new ArithmeticException("Cannot divide by zero");
                        }
                        result = a / b;
                        break;

                    case "^":
                        result = Math.pow(a, b); // power operation
                        break;
                }

                values.push(result); // push result back
            }
        }

        return values.pop(); // final result
    }

    // =========================
    // Validation
    // =========================
    public static boolean isValidExpression(String expression) {
        List<String> tokens = tokenize(expression);
        Stack<String> stack = new Stack<>();

        if (tokens.isEmpty()) return false;

        // cannot start or end with operator
        if (isOperator(tokens.get(0)) ||
                isOperator(tokens.get(tokens.size() - 1))) {
            return false;
        }

        String prev = "";

        for (String token : tokens) {

            // check valid tokens
            if (!isNumber(token) && !isOperator(token)
                    && !token.equals("(") && !token.equals(")")) {
                return false;
            }

            // check parentheses balance
            if (token.equals("(")) {
                stack.push(token);

            } else if (token.equals(")")) {
                if (stack.isEmpty()) return false;
                stack.pop();
            }

            // prevent two operators in a row
            if (isOperator(token) && isOperator(prev)) {
                return false;
            }

            prev = token;
        }

        return stack.isEmpty(); // all parentheses closed
    }

    // =========================
    // Helper Methods
    // =========================

    // split input into numbers and operators
    public static List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();
        String number = "";

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                number += ch; // build multi-digit number

            } else {
                if (!number.isEmpty()) {
                    tokens.add(number);
                    number = "";
                }

                if (ch == ' ') continue; // ignore spaces

                tokens.add(String.valueOf(ch)); // add operator
            }
        }

        if (!number.isEmpty()) {
            tokens.add(number);
        }

        return tokens;
    }

    // check if token is a number
    public static boolean isNumber(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // check if token is an operator
    public static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-")
                || token.equals("*") || token.equals("/")
                || token.equals("^");
    }

    // define operator priority
    public static int precedence(String operator) {
        if (operator.equals("+") || operator.equals("-")) {
            return 1;
        } else if (operator.equals("*") || operator.equals("/")) {
            return 2;
        } else if (operator.equals("^")) {
            return 3;
        }

        return 0;
    }

    // print queue content
    public static void printQueue(Queue<String> queue) {
        for (String item : queue) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
}