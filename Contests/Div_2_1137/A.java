package Contests.Div_2_1137;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long x = sc.nextLong();
            if (x % 4 == 2) sb.append("No\n");
            else sb.append("Yes\n");
        }
        System.out.print(sb);
        sc.close();
    }
}
