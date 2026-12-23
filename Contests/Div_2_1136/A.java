package Contests.Div_2_1136;

import java.util.*;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int x = sc.nextInt();
            long best = Long.MAX_VALUE;
            for (int k = 0; k <= 200; k++) {
                long moves = k;
                long rem = x;
                long p = k + 1;
                while (rem > 0 && p >= 2) {
                    rem -= p;
                    p--;
                    moves++;
                }
                if (rem > 0) moves += rem; // remaining attacks with power 1
                best = Math.min(best, moves);
            }
            sb.append(best).append("\n");
        }
        System.out.print(sb);
        sc.close();
    }
}