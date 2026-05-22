import java.util.Scanner;

public class lab6 {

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

      public static int getNthPrime(int n) {
          int count = 0;
          int num = 1;

          while (count < n) {
              num++;
              if (isPrime(num)) {
                  count++;
              }
          }
          return num;
        }
        public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);

                int N = scanner.nextInt();
                System.out.println(getNthPrime(N));

                scanner.close();



        }

}
