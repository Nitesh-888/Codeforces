package Contests.Div3_1142;

import java.util.Scanner;

public class A {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder ans=new StringBuilder();
        while(t-->0){
            int n=sc.nextInt();
            int max=Integer.MIN_VALUE;
            int maxIdx=0;
            for(int i=0; i<n; i++){
                int num=sc.nextInt();
                if(num>max){
                    max=num;
                    maxIdx=i;
                }
                if(i==n-1 && max==num){
                    max=num;
                    maxIdx=i;
                }
            }
            if(maxIdx==0 || maxIdx==n-1) {
                ans.append(max-1).append("\n");
            }else{
                ans.append(max-2).append("\n");
            }
        }
        System.out.print(ans);
        sc.close();
    }
}
