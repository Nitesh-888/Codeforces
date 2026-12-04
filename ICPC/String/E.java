package CodeForces.ICPC.String;

import java.util.Scanner;

public class E {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int sum=0;
        for(int i=0; i<s.length(); i++){
            sum+=s.charAt(i)-'0';
        }
        System.out.print(sum);
        sc.close();
    }
}