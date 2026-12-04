package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class I {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T = sc.nextInt();
        int[] ans=new int[T];
        for(int i=0; i<T; i++){
            int n = sc.nextInt();
            int[] arr=new int[n];
            int min=Integer.MAX_VALUE;
            for(int j=0; j<n; j++){
                arr[j]=sc.nextInt();
            }
            for(int a=0; a<n-1; a++){
                for(int b=a+1; b<n; b++){
                    min=Math.min(arr[a]+arr[b]+b-a, min);
                }
            }
            ans[i]=min;
        }
        for(int i=0; i<T; i++){
            System.out.println(ans[i]);
        }
        
        sc.close();
    }
}