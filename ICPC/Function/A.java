package CodeForces.ICPC.Function;
import java.util.Scanner;

public class A {
    public static void func(int x, int y){
        System.out.print(x+y);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        func(x, y);
        sc.close();
    }
}