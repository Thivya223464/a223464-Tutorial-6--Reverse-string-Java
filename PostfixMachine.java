import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Stack<Integer> stack = new Stack<>();
        for (String token : line.split("\\s+")) {
            if (token.equals(";")) break;

            if (token.matches("\\d{1,3}")) {
                stack.push(Integer.parseInt(token));
            } else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                switch (token) {
                    case "+": stack.push(operand1 + operand2); break;
                    case "-": stack.push(operand1 - operand2); break;
                    case "*": stack.push(operand1 * operand2); break;
                    case "/": stack.push(operand1 / operand2); break;
                }
            }
        }
        System.out.println(stack.pop());
    }
}
