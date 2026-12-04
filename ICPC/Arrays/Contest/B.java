package CodeForces.ICPC.Arrays.Contest;

import java.util.Scanner;

public class B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
            if(arr[i]==0){
                int st=0, end=i-1;
                while(end>st){
                    int temp=arr[st];
                    arr[st]=arr[end];
                    arr[end]=temp;
                    st++;
                    end--;
                }
            }
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
