import java.util.Scanner;
import java.util.Stack;

public class lab4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        Stack<Character> stack = new Stack<>();

        for (char elem : s.toCharArray()) {
            if (!stack.isEmpty() && elem == stack.peek()) {
                stack.pop();
            } else {
                stack.push(elem);
            }
        }

        if (stack.isEmpty()) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        scanner.close();
    }
}

