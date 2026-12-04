package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class e {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int max=Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            int a=sc.nextInt();
            max=Math.max(max, a);
        }
        System.out.println(max);
        sc.close();
    }
}