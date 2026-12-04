package CodeForces.ICPC.Arrays.Contest;

import java.util.Scanner;

public class F {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int i=0, j=n-1;
        while(j>=i){
            if(i==j){
                System.out.print(arr[i]);
                break;
            }
            System.out.print(arr[i]+" "+arr[j]+" ");
            i++;
            j--;
        }
        sc.close();
    }
}