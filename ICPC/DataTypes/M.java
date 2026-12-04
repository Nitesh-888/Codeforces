package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class M {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str = sc.next();
        char ch = str.charAt(0);
        if(ch>=65 && ch<=90){
            System.out.println("ALPHA");
            System.out.println("IS CAPITAL");
        }else if(ch>=97 && ch<=122){
            System.out.println("ALPHA");
            System.out.println("IS SMALL");
        }else{
            System.out.println("IS DIGIT");
        }
        sc.close();
    }
}