package CodeForces.ICPC.Function;
import java.util.Scanner;

public class G {
    public static void func(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            int x=sc.nextInt();
            min=Math.min(min, x);
            max=Math.max(max, x);
        }
        System.out.println(min+" "+max);
        sc.close();
    }
}