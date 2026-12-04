package CodeForces.ICPC.String;

import java.util.Scanner;

public class I {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=s.length();
        int i=0, j=n-1;
        boolean isPali=true;
        while(i<j){
            if(s.charAt(i++)!=s.charAt(j--)){
                isPali=false;
                break;
            }
        }
        if(isPali){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
        sc.close();
    }
}