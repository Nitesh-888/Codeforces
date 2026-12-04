package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class K   {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int min, max;
        if(a>b && a>c){
            max=a;
            min=(b<c)?b:c;
        }else if(b>c){
            max=b;
            min=(a<c)?a:c;
        }else{
            max=c;
            min=(a<b)?a:b;
        }
        System.out.println(min + " " + max);
        sc.close();
    }
}