package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class O {
    public static void fibb(int n){
        if(n==1 || n==2) {
            System.out.print(n-1);
            return;
        }
        long a=0, b=1;
        for(int i=3; i<=n; i++){
            long c=a+b;
            a=b;
            b=c;
        }
        System.out.print(b);
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();

        fibb(n);
        sc.close();
    }
}