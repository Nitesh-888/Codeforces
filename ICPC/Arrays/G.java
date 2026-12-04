package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class G {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int i=0, j=n-1;
        String isPalin="YES";
        while(j>i){
            if(arr[i++]!=arr[j--]){
                isPalin="NO";
                break;
            }
        }
        System.out.print(isPalin);
        sc.close();
    }
}