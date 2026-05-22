import java.util.*;

public class L1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();  // Количество тестов

        while (T-- > 0) {
            int N = sc.nextInt();  // Размер колоды
            LinkedList<Integer> deck = new LinkedList<>();  // Используем LinkedList для симуляции процесса

            // Восстанавливаем процесс с конца
            for (int i = N; i >= 1; i--) {
                if (!deck.isEmpty()) {
                    // Переносим последнюю карту наверх
                    deck.addFirst(deck.removeLast());
                }
                // Кладем карту i на вершину колоды
                deck.addFirst(i);
            }

            // Выводим результат для этого теста
            for (int i = 0; i < N; i++) {
                System.out.print(deck.get(i) + (i == N - 1 ? "\n" : " "));
            }
        }

        sc.close();
    }
}
