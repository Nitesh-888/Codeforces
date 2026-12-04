package CodeForces.ICPC.Arrays.Contest;

import java.util.Scanner;

public class D {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        int[] freq=new int[1002];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            freq[arr[i]]++;
        }
        int count=0;
        for(int i=0; i<n; i++){
            int curr=arr[i];
            if(freq[curr+1]>0){
                count++;
            }
        }
        System.out.print(count);
        sc.close();
    }
}