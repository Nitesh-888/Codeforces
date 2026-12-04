package CodeForces.ICPC.DataTypes;

import java.util.Scanner;

public class N {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str = sc.next();
        char ch = str.charAt(0);
        if(ch>=65 && ch<=90){
            System.out.println((char)(ch+32));
        }else{
            System.out.println((char)(ch-32));
        }
        sc.close();
    }
}