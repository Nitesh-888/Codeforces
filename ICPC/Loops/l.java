package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class l {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // int n=Math.min(a, b);
        // int gcd=1;
        // for(int i=1; i<=n; i++){
        //     if(a%i==0 && b%i==0){
        //         gcd=i;
        //     }
        // }
        // System.out.println(gcd);

        while(a>0 && b>0){
            if(a>b){
                a=a%b;
            }else{
                b=b%a;
            }
        }
        if(a==0) {
            System.out.println(b);
        }else{
            System.out.println(a);
        }
        sc.close();
    }
}