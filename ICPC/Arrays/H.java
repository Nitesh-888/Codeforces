package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class H {
    public static void mergeSort(int[] arr, int st, int end){
        if(st>=end) return;
        int mid=st+(end-st)/2;
        mergeSort(arr, st, mid);
        mergeSort(arr, mid+1, end);
        merge(arr, st, mid, end);
    }
    public static void merge(int[] arr, int st, int mid, int end){
        int n=end-st+1;
        int[] ans=new int[n];
        int idx=0;
        int i=st, j=mid+1;
        while(i<=mid && j<=end){
            if(arr[i]>arr[j]){
                ans[idx++]=arr[j++];
            }else{
                ans[idx++]=arr[i++];
            }
        }
        while(i<=mid){
            ans[idx++]=arr[i++];
        }
        while(j<=end){
            ans[idx++]=arr[j++];
        }
        for(i=0, idx=st; i<n && idx<=end; i++, idx++){
            arr[idx]=ans[i];
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        mergeSort(arr, 0, n-1);
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}