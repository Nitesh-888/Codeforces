package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class h {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        boolean isPrime=true;
        for(int i=2; i<n; i++){
            if(n%i==0){
                System.out.println("NO");
                isPrime=false;
                break;
            }
        }
        if(isPrime){
            System.out.println("YES");
        }
        sc.close();
    }
}