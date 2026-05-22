package practice;
import java.util.Scanner;

public class prac1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //1

        String name = scanner.nextLine();

        System.out.print("+");
        for (int i = 0; i < name.length() + 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");

        System.out.println("| " + name + " |");

        System.out.print("+");
        for (int i = 0; i < name.length() + 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");

        //2

        double a = scanner.nextDouble();

        double area = a * a;
        double perimeter = 4 * a;
        double diagonal = a * Math.sqrt(2);

        System.out.println(area);
        System.out.println(perimeter);
        System.out.println(diagonal);

        //3

        int grade = scanner.nextInt();
        if (grade >= 95 && grade <= 100) {
            System.out.println("A");
        }
        else if (grade >= 90 && grade <= 94) {
            System.out.println("A-");
        }
        else if (grade >= 85 && grade <= 89) {
            System.out.println("B+");
        }
        else if (grade >= 80 && grade <= 84) {
            System.out.println("B");
        }
        else if (grade >= 75 && grade <= 79) {
            System.out.println("B-");
        }
        else if (grade >= 70 && grade <= 74) {
            System.out.println("C+");
        }
        else if (grade >= 65 && grade <= 69) {
            System.out.println("C");
        }
        else if (grade >= 60 && grade <= 64) {
            System.out.println("C-");
        }
        else if (grade >= 55 && grade <= 59) {
            System.out.println("D+");
        }
        else if (grade >= 50 && grade <= 54) {
            System.out.println("D");
        }
        else if (grade <50) {
            System.out.println("F");
        }

        //4

        int A = scanner.nextInt();
        int B = scanner.nextInt();
        int C = scanner.nextInt();

        double D = Math.sqrt(B^2-4*A*C);

        if (D == 0){
            int x1 = (-B)/2*A;
            int x2 = (-B)/2*A;
            System.out.println(x1 + " " + " " + x2);
        }
        else if (D > 0) {
            double x1 = (-B+D)/2*A;
            double x2 = (-B-D)/2*A;
            System.out.println(x1 + " " + " " + x2);
        }
        else  {
            System.out.println("Fail");
        }

        //5

        double initial_balance = scanner.nextDouble();
        double interest_rate = scanner.nextDouble();
        double interest = initial_balance * (interest_rate/100);
        double new_balance = initial_balance + interest;

        System.out.println(initial_balance + "tenge");
        System.out.println(interest_rate + "%");
        System.out.println(interest + "tenge");
        System.out.println(new_balance + "tenge");

        //6

        String str = scanner.nextLine();

        String reversed_str = new StringBuilder(str).reverse().toString();

        if (str.equals(reversed_str)) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }



        scanner.close();
    }
}
