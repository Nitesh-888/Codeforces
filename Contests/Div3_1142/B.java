package Contests.Div3_1142;

import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder ans=new StringBuilder();
        while (t-->0) {
            String s=sc.next();
            int n=s.length();
            if(s.charAt(n-1)=='L'){
                ans.append("-1").append("\n");
                continue;
            }
            long len=1;
            for(int i=n-1; i>=0; i--){
                char curr=s.charAt(i);
                if(curr=='S'){
                    len+=len+1;
                }else{
                    len+=1;
                }
            }
            ans.append(len).append("\n");
        }
        System.out.print(ans);
        sc.close();
    }
}
