import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();

        String reversed_str = new StringBuilder(str).reverse().toString();

        if (str.equals(reversed_str)) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
        if (!str.isEmpty()){
            char second = str.charAt(1);
            System.out.println(second);
            char almost_last = str.charAt(str.length()-2);
            System.out.println(almost_last);
            if (second == almost_last){
                System.out.println("str is palindrome");
            }
        }
    }
}