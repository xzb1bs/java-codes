import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class lab5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Queue<Integer> borisDeck = new LinkedList<>();
        for (int i = 0; i < 5; i++) {
            borisDeck.offer(scanner.nextInt());
        }

        Queue<Integer> nursikDeck = new LinkedList<>();
        for (int i = 0; i < 5; i++) {
            nursikDeck.offer(scanner.nextInt());
        }

        int moves = 0;

        int maxMoves = 1000000;

        while (!borisDeck.isEmpty() && !nursikDeck.isEmpty() && moves < maxMoves) {
            moves++;
            int borisCard = borisDeck.poll();
            int nursikCard = nursikDeck.poll();

            if ((borisCard > nursikCard && !(borisCard == 9 && nursikCard == 0)) || (borisCard == 0 && nursikCard == 9)) {
                // Boris wins the round
                borisDeck.offer(borisCard);
                borisDeck.offer(nursikCard);
            } else {
                nursikDeck.offer(borisCard);
                nursikDeck.offer(nursikCard);
            }
        }

        if (borisDeck.isEmpty()) {
            System.out.println("Nursik " + moves);
        } else if (nursikDeck.isEmpty()) {
            System.out.println("Boris " + moves);
        } else {
            System.out.println("blin nychia");
        }

        scanner.close();
    }
}
