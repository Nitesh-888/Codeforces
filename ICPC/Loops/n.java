package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class n {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String sym = sc.next();
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int a=sc.nextInt();
            for(int j=0; j<a; j++){
                System.out.print(sym);
            }
            System.out.println();
        }
        sc.close();
    }
}