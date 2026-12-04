package CodeForces.ICPC.Function;
import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int temp=x;
        x=y;
        y=temp;
        System.out.print(x+" "+y);
        sc.close();
    }
}