import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class lab9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        String s = scanner.next();

        Queue<Integer> S_queue = new LinkedList<>();
        Queue<Integer> K_queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'S') {
                S_queue.add(i);
            } else {
                K_queue.add(i);
            }
        }

        while (!S_queue.isEmpty() && !K_queue.isEmpty()) {
            int S_front = S_queue.poll();
            int K_front = K_queue.poll();

            if (S_front < K_front) {
                S_queue.add(S_front + n);
            } else {
                K_queue.add(K_front + n);
            }
        }

        if (S_queue.isEmpty()) {
            System.out.println("KATSURAGI");
        } else {
            System.out.println("SAKAYANAGI");
        }

        scanner.close();
    }
}
