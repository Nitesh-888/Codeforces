package Contests.Div3_1142;

import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        StringBuilder ans=new StringBuilder();
        while (t-->0) {
            int n=sc.nextInt();
            int s=sc.nextInt();
            int sum=n*(n+1)/2;
            if(sum>s) {
                ans.append("-1").append("\n");
            }else if(sum==s){
                for(int i=1; i<=n; i++){
                    ans.append(i+" ");
                }
                ans.append("\n");
            }else{
                int diff=s-sum;
                int inc=diff/n;
                int rem=diff%n;
                for(int i=1; i<=n; i++){
                    if(i==n-(rem-1)){
                        ans.append(i+rem+inc+" ");
                    }else{
                        ans.append(i+inc+" ");
                    }
                }
                ans.append("\n");
            }
        }
        System.out.print(ans);
        sc.close();
    }
}
