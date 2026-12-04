package CodeForces.ICPC.Function;
import java.util.Scanner;

public class F {
    public static long pow(int x, int n){
        long ans=1;
        for(int i=0; i<n;i++){
            ans*=x;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        long ans=0;
        for(int i=2; i<=n; i+=2){
            ans+=pow(x, i);
        }
        System.out.println(ans);
        sc.close();
    }
}