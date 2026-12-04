package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class i {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int rev=0;
        int temp=n;
        while(temp%10==0){
            temp/=10;
        }
        while(temp>0){
            int last=temp%10;
            rev=rev*10 + last;
            temp/=10;
        }
        System.out.println(rev);
        if(n==rev) {
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
        sc.close();
    }
}