package Contests.college_contest.batch_contest1;

import java.util.Scanner;

public class contest5 {
    public static boolean isMeow(String s, int n){
        s=s.toLowerCase();
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<n-1; i++){
            char ch=s.charAt(i);
            if(ch!=s.charAt(i+1)){
                sb.append(ch);
            }
        }
        sb.append(s.charAt(n-1));
        return sb.toString().equals("meow");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            if(isMeow(s, n)){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }

        }
        sc.close();
    }
}
