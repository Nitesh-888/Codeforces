package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class Y {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int n=(a%100)*(b%100)*(c%100)*(d%100);
        String ans="";
        ans+=String.valueOf(n%10);
        n/=10;
        ans=String.valueOf(n%10)+ans;
        System.out.println(ans);
        sc.close();
    }
}