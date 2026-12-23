package Contests.Div_2_1141;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {

            int n = sc.nextInt();
            long x = sc.nextLong();

            long endSum = 0;
            long endMax = 0;

            long begSum = x;
            long begMax = 0;

            for (int j = 0; j < n; j++) {

                long a = sc.nextLong();

                // Original array's prefix maximum
                endMax = Math.max(endMax, a);

                // Cost without inserting x
                endSum += endMax;

                // Insert x at the beginning
                begMax = Math.max(begMax, a);
                begSum += Math.max(x, begMax);

                // Insert x at the ending
                long endingCost = endSum + Math.max(x, endMax);

                // Maximum possible cost
                long ans = Math.max(begSum, endingCost);

                System.out.print(ans + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
