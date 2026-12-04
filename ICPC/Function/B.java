package CodeForces.ICPC.Function;
import java.util.Scanner;

public class B {
    public static void func(int n){
        for(int i=1; i<=n; i++){
            System.out.print(i);
            if(i!=n) System.out.print(" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        func(n);
        sc.close();
    }
}