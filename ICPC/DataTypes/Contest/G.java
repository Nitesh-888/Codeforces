package CodeForces.ICPC.DataTypes.Contest;

import java.util.Scanner;

public class G {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        long k = sc.nextLong();
        long min=Math.min(n, Math.min(m, k));
        long count=min;
        n-=min;
        m-=min;
        k-=min;
        if(n==0 || k==0){
            System.out.println(count);
        }else{
            min=Math.min(n/2, k);
            System.out.println(count+min);
        }
        sc.close();
    }
}