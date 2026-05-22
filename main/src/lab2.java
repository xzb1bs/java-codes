import java.util.Scanner;

public class lab2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int[] li = new int[x];

        for (int i = 0; i < x; i++) {
            li[i] = scanner.nextInt();
        }

        System.out.print("-1 ");

        for (int i = 1; i < x; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (li[j] <= li[i]) {
                    System.out.print(li[j] + " ");
                    break;
                }
                if (j == 0) {
                    System.out.print("-1 ");
                }
            }
        }
    }
}
