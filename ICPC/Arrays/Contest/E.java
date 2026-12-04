package CodeForces.ICPC.Arrays.Contest;

import java.util.Scanner;

public class E {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int c1=0, c2=0;
        int[] arr=new int[n];
        int sign1=1;
        int sign2=-1;
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            if(!(sign1==1 && arr[i]>0) && !(sign1==-1 && arr[i]<0)){
                c1++;
            }
            if(!(sign2==1 && arr[i]>0) && !(sign2==-1 && arr[i]<0)){
                c2++;
            }
            sign2=(sign2==1)?-1:1;
            sign1=(sign1==1)?-1:1;
        }
        System.out.print(Math.min(c1, c2));
        sc.close();
    }
}