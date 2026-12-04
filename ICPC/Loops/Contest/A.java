package CodeForces.ICPC.Loops.Contest;

import java.util.Scanner;

public class A {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a-b>=0){
            System.out.print(a-b);
        }else{
            System.out.print("0");
        }
        sc.close();
    }
}
