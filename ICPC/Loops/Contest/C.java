package CodeForces.ICPC.Loops.Contest;

import java.util.Scanner;

public class C {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int k=sc.nextInt();
        int count=0;
        int min=Integer.MAX_VALUE;
        int ansN=(n%k==0)?n/k:n/k+1;
        int[] ans=new int[ansN];
        int idx=0;
        for(int i=0; i<n; i++){
            int a=sc.nextInt();
            min=Math.min(min, a);
            count++;
            if(count==k || i==n-1){
                ans[idx++]=min;
                count=0;
                min=Integer.MAX_VALUE;
            }
        }
        for(int i=0; i<ans.length; i++){
            System.out.print(ans[i]+" ");
        }
        sc.close();
    }
} 
