import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(isBalanced(sc.nextLine()) ? "Balance" : "Not balance");
    }

    static boolean isBalanced(String html) {
        Stack<String> stack = new Stack<>();
        // group(1) is "/" for a closing tag, group(2) is the tag name
        Matcher m = Pattern.compile("<(/?)([pbiu])>", Pattern.CASE_INSENSITIVE).matcher(html);

        while (m.find()) {
            String name = m.group(2).toLowerCase();
            if (m.group(1).isEmpty()) {
                stack.push(name);
            } else if (stack.isEmpty() || !stack.pop().equals(name)) {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
