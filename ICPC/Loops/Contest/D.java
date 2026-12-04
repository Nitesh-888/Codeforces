package CodeForces.ICPC.Loops.Contest;

import java.util.Scanner;

public class D {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        long[] ans=new long[n];
        for(int i=0; i<n; i++){
            long l=sc.nextLong();
            long r=sc.nextLong();
            long a=Math.min(l, r);
            long b=Math.max(l, r);
            long sum=(b*(b+1)/2)-(a-1)*a/2;
            ans[i]=sum;
        }
        for(int i=0; i<n; i++){
            System.out.println(ans[i]);
        }
        sc.close();
    }
}