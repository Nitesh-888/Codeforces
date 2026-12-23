package Contests.college_contest.batch_contest1;

import java.util.Scanner;

public class contest4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int h=sc.nextInt();
        int width=0;
        for(int i=0; i<n; i++){
            int curr=sc.nextInt();
            if(curr<=h){
                width++;
            }else{
                width+=2;
            }
        }
        System.out.print(width);
        sc.close();
    }
}
