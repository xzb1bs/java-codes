import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("size of array:");
        int size = scanner.nextInt();

        int[] array = new int[size];
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
                if (array[i] > max1) {
                    max3 = max2;
                    max2 = max1;
                    max1 = array[i];
                }
                else if (array[i] > max2 ) {
                    max3 = max2;
                    max2 = array[i];
                }
                else if (array[i] > max3 ) {
                    max3 = array[i];
                }
        }
        System.out.println("max1: " + max1);
        System.out.println("max2: " + max2);
        System.out.println("max3: " + max3);

        scanner.close();
    }
}
