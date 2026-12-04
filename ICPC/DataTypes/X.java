package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class X {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        if(c>=a && c<=b){
            if(d>b){
                System.out.println(c+" "+b);
            }else{
                System.out.println(c+" "+d);
            }
        }else if(c<=a && a<=d){
            if(b>d){
                System.out.println(a+" "+d);
            }else{
                System.out.println(a+" "+b);
            }
        }else{
            System.out.println("-1");
        }

        /* 
        //Another way
        // Find the boundaries of the potential intersection
            long startIntersection = Math.max(l1, l2);
            long endIntersection = Math.min(r1, r2);
            
        // Check if a valid intersection exists
        if (startIntersection <= endIntersection) {
            System.out.println(startIntersection + " " + endIntersection);
        } else {
            System.out.println(-1);
        }
        */
        sc.close();
    }
}