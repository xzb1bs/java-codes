import java.util.Scanner;

public class lab8 {

    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (isPrime(Integer.parseInt(scanner.nextLine()))) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
        scanner.close();
    }
}
