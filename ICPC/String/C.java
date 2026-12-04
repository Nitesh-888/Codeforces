package CodeForces.ICPC.String;

import java.util.Scanner;

public class C {
    public static void compare(String s1, String s2){
        int n1=s1.length();
        int n2=s2.length();
        int i=0, j=0;
        while(i<n1 && j<n2){
            char ch1=s1.charAt(i);
            char ch2=s2.charAt(j);
            if(ch1==ch2){
                i++;
                j++;
            }else if(ch1>ch2){
                System.out.println(s2);
                return;
            }else{
                System.out.println(s1);
                return;
            }
        }
        if(i<n1){
            System.out.println(s2);
            return;
        }else{
            System.out.println(s1);
            return;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();
        compare(s1, s2);
        sc.close();
    }
}