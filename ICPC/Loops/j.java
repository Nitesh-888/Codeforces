package CodeForces.ICPC.Loops;

import java.util.Scanner;
import java.util.Arrays;

public class j {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        boolean[] isPrime = new boolean[n+1];
        Arrays.fill(isPrime, true);
        isPrime[0]=false;
        isPrime[1]=false;
        for(int i=2; i<=n; i++){
            if(isPrime[i]){
                System.out.print(i + " ");
                for(int j=i*2; j<=n; j+=i){
                    isPrime[j]=false;
                }
            }
        }
        sc.close();
    }
}