/*import java.util.Scanner;
import java.util.Stack;

public class L2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] ages = new int[N];

        for (int i = 0; i < N; i++) {
            ages[i] = sc.nextInt();
        }

        Stack<Integer> stack = new Stack<>();
        int[] result = new int[N];

        for (int i = 0; i < N; i++) {
            while (!stack.isEmpty() && ages[stack.peek()] >= ages[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek() + 1;
            }

            stack.push(i);
        }

        for (int i = 0; i < N; i++) {
            System.out.print(result[i] + " ");
        }
    }
}*/

import java.util.Scanner;
import java.util.Stack;

public class L2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] ages = new int[N];

        for (int i = 0; i < N; i++) {
            ages[i] = sc.nextInt();
        }

        Stack<Integer> stack = new Stack<>();
        int[] result = new int[N];

        for (int i = 0; i < N; i++) {
            while (!stack.isEmpty() && ages[stack.peek()] >= ages[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek() + 1;
            }

            stack.push(i);
        }

        for (int i = 0; i < N; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
