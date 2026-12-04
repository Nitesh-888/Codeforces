package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class u {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int ans=0;
        for(int i=1; i<=n; i++){
            int digSum=0;
            int temp=i;
            while(temp>0){
                digSum+=temp%10;
                temp/=10;
            }
            if(digSum>=a && digSum<=b){
                ans+=i;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}