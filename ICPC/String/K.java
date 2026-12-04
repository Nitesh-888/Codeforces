package CodeForces.ICPC.String;

import java.util.Scanner;

public class K {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            String s1=sc.next();
            String s2=sc.next();
            int n1=s1.length();
            int n2=s2.length();
            int a=0, b=0;
            StringBuilder sb=new StringBuilder();
            while(a<n1 && b<n2){
                sb.append(s1.charAt(a++));
                sb.append(s2.charAt(b++));
            }
            while(a<n1){
                sb.append(s1.charAt(a++));
            }
            while(b<n2){
                sb.append(s2.charAt(b++));
            }
            System.out.println(sb);
        }
        sc.close();
    }
}