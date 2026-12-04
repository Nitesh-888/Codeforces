package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class M {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        int minIdx=0, maxIdx=0;
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if(arr[minIdx]>arr[i]){
                minIdx=i;
            }
            if(arr[maxIdx]<arr[i]){
                maxIdx=i;
            }
        }
        //swap
        int temp=arr[minIdx];
        arr[minIdx]=arr[maxIdx];
        arr[maxIdx]=temp;
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}