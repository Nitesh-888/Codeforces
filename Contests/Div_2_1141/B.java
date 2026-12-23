package Contests.Div_2_1141;
import java.util.Scanner;

public class B {
    public static int gcd(int x, int y) {
        while (y != 0) {
            int temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a == b) {
                System.out.println(-1);
                continue;
            }
            for (int c = 2; ; c++) {
                if (gcd(a, c) != gcd(b, c)) {
                    System.out.println(c);
                    break;
                }
            }
        }
        sc.close();
    }
}
