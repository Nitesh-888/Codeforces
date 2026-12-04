package CodeForces.ICPC.Arrays.Contest;

import java.util.Arrays;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        long sum=0;
        for(int i=n-1; i>n-k-1; i--){
            if(arr[i]>0){
                sum+=arr[i];
            }
        }
        System.out.print(sum);
        sc.close();
    }
}
