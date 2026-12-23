package Contests.Div_2_1139;

import java.util.Scanner;

public class B {
    // Give TLE 
    // public static boolean isValid(int x, int k, int lastJusp, Boolean[][][] memo){
    //     if(x==0 && k==0) return memo[x][k][lastJusp]=true;
    //     if(x<0 || k<=0) return false;
    //     if(x==0 && k>=1) return memo[x][k][lastJusp]=false;
    //     if(memo[x][k][lastJusp]!=null) return memo[x][k][lastJusp];
    //     if(lastJusp==1){
    //         return memo[x][k][lastJusp]=(isValid(x-2, k-1, 2, memo) || isValid(x-3, k-1, 3, memo));
    //     }else if(lastJusp==2){
    //         return memo[x][k][lastJusp]=(isValid(x-1, k-1, 1, memo) || isValid(x-3, k-1, 3, memo));
    //     }else{
    //         return memo[x][k][lastJusp]=(isValid(x-1, k-1, 1, memo) || isValid(x-2, k-1, 2, memo));
    //     }
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            long x=sc.nextLong();
            long k=sc.nextLong();

            long minDist = k + (k / 2);
            long maxDist = 3 * k - (k / 2);
            
            if (x >= minDist && x <= maxDist) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();  
    }
}
