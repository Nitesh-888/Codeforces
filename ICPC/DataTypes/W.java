package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class W {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        char s = sc.next().charAt(0);
        int b = sc.nextInt();
        char q = sc.next().charAt(0);
        int c = sc.nextInt();
        switch (s) {
            case '+':
                int n1=a+b;
                if(n1==c){
                    System.out.println("Yes");
                }else{
                    System.out.println(n1);
                }
                break;
            case '-': 
                int n2=a-b;
                if(n2==c){
                    System.out.println("Yes");
                }else{
                    System.out.println(n2);
                }
                break;
            case '*':
                int n3=a*b;
                if(n3==c){
                    System.out.println("Yes");
                }else{
                    System.out.println(n3);
                }
            default:
                break;
        }
        sc.close();
    }
}