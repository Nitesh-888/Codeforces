package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class Z {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        double lhs=b*Math.log(a);
        double rhs=d*Math.log(c);
        if(lhs>rhs){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
        sc.close();
    }
}