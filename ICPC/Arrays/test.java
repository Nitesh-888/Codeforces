package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class test {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int l = sc.nextInt();
            int r = sc.nextInt();
            int sum=0;
            for(int j=l; j<=r; j++){
                sum+=j;
            }
            System.out.println(sum);
        }
        sc.close();
    }
}