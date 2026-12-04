package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class E {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        int minPos=0;
        for(int i=1; i<n; i++){
            if(min>arr[i]){
                min=arr[i];
                minPos=i;
            }
        }
        System.out.print(min+" "+(minPos+1));
        sc.close();
    }
}