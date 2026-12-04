package CodeForces.ICPC.Loops;
import java.util.Scanner;

public class g {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){
            int num=sc.nextInt();
            long fact=1;
            for(int j=1; j<=num; j++){
                fact*=j;
            }
            System.out.println(fact);
        }
        sc.close();
    }
}