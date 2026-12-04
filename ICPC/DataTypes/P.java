package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class P {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String n = sc.next();
        int num=n.charAt(0)-'0';
        if((num&1)==0){
            System.out.println("EVEN");
        }else{
            System.out.println("ODD");
        }
        sc.close();
    }
}