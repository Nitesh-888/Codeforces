package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class H {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        float x=(float)(a)/(float)(b);
        int num=(int)(x);
        float deci=x-num;
        int round = (deci<0.5)?num:num+1;
        int ceil = (deci==0)?num:(num+1);
        System.out.println("floor "+a+" / "+b+" = "+num);
        System.out.println("ceil "+a+" / "+b+" = "+ceil);
        System.out.println("round "+a+" / "+b+" = "+round);
        sc.close();
    }
}