package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class r {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        while(a>0 && b>0){
            int st=Math.min(a, b);
            int end=Math.max(a, b);
            int sum=0;
            for(int i=st; i<=end; i++){
                sum+=i;
                System.out.print(i+" ");
            }
            System.out.println("sum ="+sum);
            
            a=sc.nextInt();
            b=sc.nextInt();
        }
        sc.close();
    }
}