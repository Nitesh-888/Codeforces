package Contests.college_contest.batch_contest1;

import java.util.Scanner;
public class contest3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int curr=0;
        int max=0;
        for(int i=0; i<n; i++){
            int a=sc.nextInt();
            int b=sc.nextInt();
            curr-=a;
            curr+=b;
            max=Math.max(max, curr);
        }
        System.out.print(max);
        sc.close();
    }
}
