package CodeForces.ICPC.String;

import java.util.Scanner;

public class F {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            String s=sc.next();
            int n=s.length();
            if(n>10){
                System.out.println(s.charAt(0)+String.valueOf((n-2))+s.charAt(n-1));
            }else{
                System.out.println(s);
            }
        }
        sc.close();
    }
}