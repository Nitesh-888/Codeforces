package CodeForces.ICPC.Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class Z {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] arr=new int[n];
        int[] queries=new int[q];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<q; i++){
            queries[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i=0; i<q; i++){
            boolean isFound=false;
            int tar=queries[i];
            int st=0, end=n-1;
            while(st<=end){
                int mid=st+(end-st)/2;
                if(arr[mid]==tar){
                    isFound=true;
                    break;
                }else if(arr[mid]>tar){
                    end=mid-1;
                }else{
                    st=mid+1;
                }
            }
            if(isFound){
                System.out.println("found");
            }else{
                System.out.println("not found");
            }
        }
        sc.close();
    }
}