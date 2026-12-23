package Contests.college_contest.contest1;
import java.util.Scanner;

public class C {
    //C. Clock and Strings
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            int d=sc.nextInt();
            int min1=Math.min(a, b);
            int max1=Math.max(a, b);
            boolean flagA=false;
            boolean flagB=false;
            if(min1 == c || min1 == d || max1 == c || max1 == d){
                System.out.println("NO");
                continue;
            }
            for(int j=min1; j!=max1; j=((j+1)%12==0?12:(j+1)%12)){
                if(j==min1 || j==max1){
                    continue;
                }
                if(j==0){
                    j=12;
                }

                if(j==c){
                    flagA=true;
                }
                if(j==d){
                    flagB=true;
                }
            }
            if((flagA && !flagB) || (!flagA && flagB)){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
        
        sc.close();
    }
}