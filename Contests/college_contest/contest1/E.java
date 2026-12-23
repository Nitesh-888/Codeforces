package Contests.college_contest.contest1;
import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            int[] arr=new int[n];
            int totalAnd=~0;
            int count=0;
            for(int j=0; j<n; j++){
                arr[j]=sc.nextInt();
                totalAnd&=arr[j];
                if(totalAnd==0){
                    count++;
                    totalAnd=~0;
                }
            }
            if(count==0){
                count=1;
            }
            System.out.println(count);
        }
        
        sc.close();
    }
}