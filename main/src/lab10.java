import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class lab10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deque<Integer> deque = new LinkedList<>();

        while (scanner.hasNext()) {
            String command = scanner.next();

            if (command.equals("+")) {
                int num = scanner.nextInt();
                deque.addFirst(num);
            } else if (command.equals("-")) {
                int num = scanner.nextInt();
                deque.addLast(num);
            } else if (command.equals("*")) {
                if (deque.isEmpty()) {
                    System.out.println("error");
                } else {
                    int sum = deque.peekFirst() + deque.peekLast();
                    System.out.println(sum);
                    deque.pollFirst();
                    if (!deque.isEmpty()) {
                        deque.pollLast();
                    }
                }
            } else if (command.equals("!")) {
                break;
            }
        }

        scanner.close();
    }
}
