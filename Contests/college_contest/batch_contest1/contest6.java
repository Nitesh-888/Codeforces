package Contests.college_contest.batch_contest1;

import java.util.Scanner;

public class contest6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        int r=sc.nextInt();
        int i=1;
        int rem=k%10;
        while(rem!=0 && rem!=r){
            i++;
            rem=(k*i)%10;
        }
        System.out.println(i);
        sc.close();
    }
}
