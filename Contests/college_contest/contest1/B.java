package Contests.college_contest.contest1;
import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            int wt2=0;
            int wt1=0;
            for(int j=0; j<n; j++){
                int num=sc.nextInt();
                if(num==1){
                    wt1+=num;
                
                }
                if(num==2){
                    wt2+=num;
                }
            }
            if(((wt1%2)==0)){
                if(((wt2/2)%2)==0){
                    sb.append("YES\n");
                }else{
                    if(wt1>=2){
                        sb.append("YES\n");
                    }else{
                        sb.append("NO\n");
                    }
                }
            }else{
                sb.append("NO\n");
            }
        }
        System.out.println(sb);
        
        sc.close();
    }
}