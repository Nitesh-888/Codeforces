package Contests.Div_3_1140;

import java.util.*;

public class A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            int min=Integer.MAX_VALUE;
            for(int j=0; j<n; j++){
                int num=sc.nextInt();
                if((num+1)%3!=0){
                min=Math.min(num, min);
                }
            }
            if(min==Integer.MAX_VALUE){
                System.out.println("-1");
            }else{
                System.out.println(min);
            }
        }
        sc.close();
    }
}