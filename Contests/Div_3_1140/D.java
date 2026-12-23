package Contests.Div_3_1140;

import java.util.*;

public class D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            int idx=1;
            char prev=s.charAt(0);
            long totalPassOver=0;
            for(int j=1; j<n; j++){
                char curr=s.charAt(j);
                if(((prev=='L' || prev=='R') && (curr=='U' || curr=='D')) || ((prev=='U' || prev=='D') && (curr=='L' || curr=='R'))){
                    idx=1;
                }else if(prev!=curr){
                    totalPassOver+=idx;
                    idx++;
                }else{
                    idx++;
                }
                prev=curr;
            }
            System.out.println(totalPassOver);
        }
        sc.close();
    }
}