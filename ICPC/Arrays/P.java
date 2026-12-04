package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class P {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        boolean isAllEven=true;
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if(arr[i]%2!=0){
                isAllEven=false;
            }
        }
        int count=0;
        while(isAllEven){
            count++;
            for(int i=0; i<n; i++){
                arr[i]=arr[i]/2;
                if(arr[i]%2!=0){
                    isAllEven=false;
                }
            }
        }
        System.out.print(count);
        sc.close();
    }
}