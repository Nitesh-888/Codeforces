package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class y {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int a=0;
        int b=1;
        if(n==1){
            System.out.print("0");
        }else if(n==2){
            System.out.println("0 1");
        }else{
            System.out.print("0 1 ");
            for(int i=3; i<=n; i++){
                System.out.print(a+b + " ");
                int next=a+b;
                a=b;
                b=next;
            }
        }
        sc.close();
    }
}