package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class V {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        String s = sc.next();
        int b = sc.nextInt();
        char ch=s.charAt(0);
        switch (ch) {
            case '>':
                if(a>b){
                    System.out.println("Right");
                }else{
                    System.out.println("Wrong");
                }
                break;
            case '<':
                if(a<b){
                    System.out.println("Right");
                }else{
                    System.out.println("Wrong");
                }
                break;
            case '=':
                if(a==b){
                    System.out.println("Right");
                }else{
                    System.out.println("Wrong");
                }
                break;
            
            default:

                break;
        }
        sc.close();
    }
}