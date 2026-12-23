package Contests.Div_4_1134;

import java.util.Scanner;

public class B {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        int[] ans=new int[t];
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            char curr='R';
            int count=0;
            for(int j=0; j<n; j++){
                char ch=s.charAt(j);
                if(ch!=curr){
                    curr=ch;
                    count++;
                }
                curr=(curr=='R')?'B':'R';
            }
            ans[i]=count;
        }
        for(int i=0; i<t; i++){
            System.out.println(ans[i]);
        }
        sc.close();
    }
}