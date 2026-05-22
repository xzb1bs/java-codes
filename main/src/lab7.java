import java.util.ArrayList;
import java.util.Scanner;

public class lab7 {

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

    public static ArrayList<Integer> generatePrimes(int limit) {
        ArrayList<Integer> primes = new ArrayList<>();
        int num = 2;
        while (primes.size() < limit) {
            if (isPrime(num)) {
                primes.add(num);
            }
            num++;
        }
        return primes;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        ArrayList<Integer> primes = generatePrimes(5000);
        ArrayList<Integer> superPrimes = new ArrayList<>();

        for (int i = 0; i < primes.size(); i++) {
            if (isPrime(i + 1)) {
                superPrimes.add(primes.get(i));
            }
        }

        if (n > superPrimes.size()) {
            System.out.println("N is too large. Try a smaller number.");
        } else {
            System.out.println(superPrimes.get(n - 1));
        }

        scanner.close();
    }
}
