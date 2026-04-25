import java.util.*;

public class PerformanceTest {

    public static void main(String[] args) {

        int[] sizes = {1000, 5000, 10000, 20000}; // Input sizes
        int trials = 5; // Number of trials per size

        // Warm-up to reduce JVM startup effects
        String warm = generateExpression(1000);
        Queue<String> wp = ExpressionEvaluator.infixToPostfix(warm);
        ExpressionEvaluator.evaluatePostfix(new LinkedList<>(wp));

        // Test infix to postfix performance
        testInfixToPostfix(sizes, trials);
        System.out.println();

        // Test postfix evaluation performance
        testEvaluatePostfix(sizes, trials);
    }

    // Measures performance of infix → postfix conversion
    public static void testInfixToPostfix(int[] sizes, int trials) {
        System.out.println("=== Infix to Postfix ===");
        System.out.println("Input Size | Trial 1 | Trial 2 | Trial 3 | Trial 4 | Trial 5 | Average");

        for (int n : sizes) {
            long total = 0; // Total execution time

            System.out.print(n + " | ");

            for (int i = 1; i <= trials; i++) {
                String exp = generateExpression(n); // Generate random expression

                long start = System.nanoTime(); // Start timing
                ExpressionEvaluator.infixToPostfix(exp);
                long end = System.nanoTime(); // End timing

                long time = end - start; // Execution time
                total += time;

                System.out.print(time + " | ");
            }

            long average = total / trials; // Average time
            System.out.println(average);
        }
    }

    // Measures performance of postfix evaluation
    public static void testEvaluatePostfix(int[] sizes, int trials) {
        System.out.println("=== Evaluate Postfix ===");
        System.out.println("Input Size | Trial 1 | Trial 2 | Trial 3 | Trial 4 | Trial 5 | Average");

        for (int n : sizes) {
            long total = 0; // Total execution time

            System.out.print(n + " | ");

            for (int i = 1; i <= trials; i++) {
                String exp = generateExpression(n); // Generate expression
                Queue<String> postfix = ExpressionEvaluator.infixToPostfix(exp); // Convert to postfix

                long start = System.nanoTime(); // Start timing
                ExpressionEvaluator.evaluatePostfix(new LinkedList<>(postfix));
                long end = System.nanoTime(); // End timing

                long time = end - start;
                total += time;

                System.out.print(time + " | ");
            }

            long average = total / trials; // Average time
            System.out.println(average);
        }
    }

    // Generates a random arithmetic expression of size n
    public static String generateExpression(int n) {
        Random rand = new Random();
        String[] ops = {"+", "-", "*", "/"}; // Operators

        StringBuilder exp = new StringBuilder();

        for (int i = 0; i < n; i++) {
            exp.append(rand.nextInt(10) + 1); // Random number (1–10)

            if (i < n - 1) {
                exp.append(" ").append(ops[rand.nextInt(4)]).append(" "); // Add operator
            }
        }

        return exp.toString(); // Return expression
    }
}