import java.util.Scanner;

public class lab3 {

    public static void processString(StringBuilder a) {
        int p = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == '#') {
                p--;
            } else {
                a.setCharAt(p++, a.charAt(i));
            }
        }
        a.delete(p, a.length());
    }

    public static void solve() {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.next();
        String b = scanner.next();

        StringBuilder aBuilder = new StringBuilder(a);
        StringBuilder bBuilder = new StringBuilder(b);

        processString(aBuilder);
        processString(bBuilder);

        if (aBuilder.toString().equals(bBuilder.toString())) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        scanner.close();
    }

    public static void main(String[] args) {
        solve();
    }
}
