package CodeForces.ICPC.String;

import java.util.Scanner;

public class B {
    public static void helper(String s){
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<n; i++){
            char ch=s.charAt(i);
            if(ch=='\\'){
                System.out.println(sb.toString());
                return;
            }else{
                sb.append(ch);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        helper(s);
        sc.close();
    }
}