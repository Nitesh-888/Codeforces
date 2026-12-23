package Contests.Div_2_1139;

import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            StringBuilder sb=new StringBuilder(s);
            int count=1;
            for(int j=n-2; j>=0; j--){
                char curr=sb.charAt(j);
                count++;
                if(curr!=sb.charAt(j+1)){
                    count=1;
                }
            }
            System.out.println(count);
        }
        sc.close();       
    }
    
}