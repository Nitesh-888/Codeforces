package Contests.college_contest.batch_contest1;

import java.util.Scanner;

public class contest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=sc.nextInt();
        int countDays=0;
        for(int i=0; i<n; i++){
            int currTime=sc.nextInt();
            if(t<=0) continue;
            if(currTime<86400){
                t-=86400-currTime;
            }
            countDays++;
        }
        System.out.print(countDays);
        sc.close();
    }
}
