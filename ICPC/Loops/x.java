package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class x {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int num=sc.nextInt();
            int count=0;
            while(num>0){
                int rem=num%2;
                if(rem==1){
                    count++;
                }
                num/=2;
            }
            System.out.println((1<<count)-1);
        }
        sc.close();
    }
}