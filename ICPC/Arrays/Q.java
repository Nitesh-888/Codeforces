package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class Q {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        int[] ans=new int[t];
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            int[] arr=new int[n];
            for(int j=0; j<n; j++){
                arr[j]=sc.nextInt();
            }
            int count=0;
            for(int a=0; a<n; a++){
                count++;
                for(int b=a+1; b<n; b++){
                    if(arr[b]>arr[b-1]){
                        count++;
                    }else{
                        break;
                    }
                }
            }
            ans[i]=count;
        }
        for(int i=0; i<t; i++){
            System.out.println(ans[i]);
        }
        sc.close();
    }
}