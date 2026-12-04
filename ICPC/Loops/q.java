package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class q {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int num=sc.nextInt();
            if(num==0){
                System.out.print("0");
            }
            while(num>0){
                int lg=num%10;
                System.out.print(lg+" ");
                num/=10;
            }
            System.out.println();
        }
        sc.close();
    }
}