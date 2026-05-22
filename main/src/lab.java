import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.Deque;
import java.util.Scanner;

public class lab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int testCases = scanner.nextInt();

        for (int t = 0; t < testCases; t++) {
            Deque<Integer> deque = new ArrayDeque<>();
            int n = scanner.nextInt();

            for (int i = n; i > 0; i--) {
                deque.addFirst(i);
                rotate(deque, i);
            }

            for (int num : deque) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void rotate(Deque<Integer> deque, int positions) {
        for (int i = 0; i < positions; i++) {
            int last = deque.removeLast();
            deque.addFirst(last);
        }
    }
}
