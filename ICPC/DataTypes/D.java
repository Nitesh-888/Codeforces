package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class D {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        System.out.println("Difference = "+((a*b)-(c*d)));
        sc.close();
    }
}