package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class R {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[n];
        int[] freq=new int[10000001];
        boolean isPermu=true;
        for(int i=0; i<n; i++){
            a[i]=sc.nextInt();
            freq[a[i]]++;
        }
        for(int i=0; i<n; i++){
            b[i]=sc.nextInt();
            if(freq[b[i]]>0){
                freq[b[i]]--;
            }else{
                isPermu=false;
                break;
            }
        }
        if(isPermu){
            System.out.print("yes");
        }else{
            System.out.print("no");
        }
        sc.close();
    }
}