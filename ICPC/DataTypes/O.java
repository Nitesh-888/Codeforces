package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class O {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String x = sc.next();
        int a, b;
        char s;
        for(int i=0; i<x.length(); i++){
            char ch=x.charAt(i);
            if(ch=='+' || ch=='-' || ch=='*' || ch=='/'){
                s=ch;
                a=Integer.parseInt(x.substring(0, i));
                b=Integer.parseInt(x.substring(i+1));
                switch (s) {
                    case '+':
                        System.out.println(a+b);
                        break;
                    case '-':
                        System.out.println(a-b);
                        break;
                    case '*':
                        System.out.println(a*b);
                        break;
                    case '/':
                        System.out.println(a/b);
                        break;
                    default:
                        System.out.println("Invalid expression");
                        break;
                }
                break;
            }
        }
    }
}