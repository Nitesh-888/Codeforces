package CodeForces.ICPC.Loops.Contest;


import java.util.Scanner;

public class F {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int max=0;
        for(int i=0; i<n; i++){
            long x=sc.nextLong();
            int count=0;
            while((x&1)!=1){
                x>>=1;
                count++;
            }
            max=Math.max(max, count);
        }
        System.out.print(max);

        sc.close();
    }
}