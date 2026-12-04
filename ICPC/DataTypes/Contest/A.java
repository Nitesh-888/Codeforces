package CodeForces.ICPC.DataTypes.Contest;

import java.util.Scanner;

public class A {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float x=sc.nextFloat();
        float p=sc.nextFloat();
        System.out.println(p/((100-x)/100));

        sc.close();
    }
}