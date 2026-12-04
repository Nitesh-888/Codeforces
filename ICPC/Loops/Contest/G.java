package CodeForces.ICPC.Loops.Contest;

import java.util.ArrayList;
import java.util.Scanner;

public class G {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            long n=sc.nextLong();
            long s=sc.nextLong();
            long max=n*(n+1)/2;
            if(max<s){
                System.out.println("-1");
                continue;
            }
            ArrayList<Long> ans=new ArrayList<>();
            for(long j=n; j>=1; j--){
                if(s>=j){
                    s-=j;
                    ans.add(j);
                }
                if(s==0) break;
            }
            for(int j=0; j<ans.size(); j++){
                System.out.print(ans.get(j)+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
