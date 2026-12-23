package Contests.Div_4_1134;

import java.util.Arrays;
import java.util.Scanner;

public class C {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            int[] arr=new int[n];
            for(int j=0; j<n; j++){
                arr[j]=sc.nextInt();
            }
            Arrays.sort(arr);
            int[] nwArr=new int[n];
            nwArr[0]=arr[0];
            boolean dr=false;
            int st=1, end=n-1;
            int freq=1;
            int count=0;
            for(int j=1; j<n; j++){
                if(arr[j]==arr[j-1]){
                    if(dr){
                        nwArr[st++]=arr[j];
                    }else{
                        nwArr[end--]=arr[j];
                    }
                    dr=(dr)?false:true;
                    freq++;
                }else{
                    nwArr[st++]=arr[j];
                    dr=false;
                    if(freq<=2){
                        count+=freq;
                    }else{
                        count+=2;
                    }
                    freq=1;
                }
            }
            if(freq<=2){
                count+=freq;
            }else{
                count+=2;
            }
            System.out.println(count);
            for(int j=0; j<n; j++){
                System.out.print(nwArr[j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}