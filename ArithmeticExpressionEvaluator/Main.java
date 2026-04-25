import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter infix expression (with spaces): ");
        String expression = input.nextLine();

        if (!ExpressionEvaluator.isValidExpression(expression)) {
            System.out.println("Invalid expression ");
            return;
        }

        Queue<String> postfix = ExpressionEvaluator.infixToPostfix(expression);

        System.out.print("Infix Expression: ");
        System.out.println(expression);

        System.out.print("Postfix Expression: ");
        ExpressionEvaluator.printQueue(postfix);

        double result = ExpressionEvaluator.evaluatePostfix(new LinkedList<>(postfix));

        System.out.println("Result: " + result);
    }
}
