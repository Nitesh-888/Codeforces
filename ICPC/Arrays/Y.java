package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class Y {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] arr=new int[n];
        long[] ans=new long[q];
        long[] preSum=new long[n];
        
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if(i==0){
                preSum[0]=arr[i];
            }else{
                preSum[i]=preSum[i-1]+arr[i];
            }
        }
        for(int i=0; i<q; i++){
            int a=sc.nextInt()-1;
            int b=sc.nextInt()-1;
            ans[i]=preSum[b]-preSum[a]+arr[a];
        }
        for(int i=0; i<q; i++){
            System.out.println(ans[i]);
        }

        sc.close();
    }
}