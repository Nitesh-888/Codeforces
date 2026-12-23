package Contests.college_contest.batch_contest1;

import java.util.Scanner;

public class contest2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next();
        int count=0;
        for(int i=1; i<n; i++){
            char ch=s.charAt(i);
            if(ch==s.charAt(i-1)){
                count++;
            }
        }
        System.out.print(count);
        sc.close();
    }
}
