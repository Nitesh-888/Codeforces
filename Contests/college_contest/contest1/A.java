package Contests.college_contest.contest1;
import java.util.Scanner;
//https://codeforces.com/group/KFmqOHiqtN/contests
public class A {
    public static void func(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            if(a+b==c){
                System.out.println("+");
            }
            if(a-b==c){
                System.out.println("-");
            }
        }
        
        sc.close();
    }
}