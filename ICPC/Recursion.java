package CodeForces.ICPC;
import java.util.Scanner;

public class Recursion {
    public static void a(int n){
        if(n<=0) return;
        System.out.println("I love Recursion");
        a(n-1);
    }
    public static void b(int n){
        if(n<=0) return;
        b(n-1);
        System.out.println(n);
    }
    public static void c(int n){
        if(n==1) {
            System.out.print(n);
            return;
        }
        System.out.print(n+" ");
        c(n-1);
    }
    public static void d(int n){
        if(n<=9) {
            System.out.print(n+" ");
            return;
        }
        int lg=n%10;
        n/=10;
        d(n);
        System.out.print(lg+" ");
    }
    public static long j(int n){
        if(n==1) return 1;
        return n*j(n-1);
    }
    public static String e(int n){
        if(n<=1) return String.valueOf(n);
        int lg=n%2;
        n>>=1;
        return e(n) + String.valueOf(lg);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            System.out.println(e(sc.nextInt()));
        }    
        // System.out.print(j(n));
        sc.close();
    }
}
