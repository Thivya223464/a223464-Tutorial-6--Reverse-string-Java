import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(convert(sc.nextLine()));
    }

    static int precedence(String op) {
        if (op.equals("*") || op.equals("/")) return 2;
        if (op.equals("+") || op.equals("-")) return 1;
        return 0; // "("
    }

    static String convert(String infix) {
        Stack<String> stack = new Stack<>();
        StringBuilder out = new StringBuilder();
        // Put spaces around symbols so "3+4" and "3 + 4" both work.
        // The long dash is replaced in case it is copied from the question sheet.
        String spaced = infix.replace('–', '-')
                             .replaceAll("([-+*/()])", " $1 ").trim();

        for (String token : spaced.split("\\s+")) {
            if (token.matches("\\d+")) {
                out.append(token).append(' ');
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.peek().equals("(")) {
                    out.append(stack.pop()).append(' ');
                }
                stack.pop(); // remove "("
            } else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(token)) {
                    out.append(stack.pop()).append(' ');
                }
                stack.push(token);
            }
        }
        while (!stack.isEmpty()) {
            out.append(stack.pop()).append(' ');
        }
        return out.toString().trim();
    }
}
