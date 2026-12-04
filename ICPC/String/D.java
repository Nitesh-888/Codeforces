package CodeForces.ICPC.String;
import java.util.Scanner;

public class D {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        System.out.println(s1.length()+" "+s2.length());
        System.out.println(s1+s2);
        System.out.print(s2.charAt(0)+s1.substring(1)+" "+s1.charAt(0)+s2.substring(1));
        sc.close();
    }
}