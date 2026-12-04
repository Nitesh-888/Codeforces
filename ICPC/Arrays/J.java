package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class J {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        int min=Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            min=Math.min(min, arr[i]);
        }
        int count=0;
        for(int i=0; i<n; i++){
            if(arr[i]==min){
                count++;
            }
        }
        if((count&1)==1){
            System.out.print("Lucky");
        }else{
            System.out.print("Unlucky");
        }
        sc.close();
    }
}