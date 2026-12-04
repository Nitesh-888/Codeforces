package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class U {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[m];
        for(int i=0; i<n; i++){
            a[i]=sc.nextInt();
        }
        for(int i=0; i<m; i++){
            b[i]=sc.nextInt();
        }
        int idx=0;
        boolean isSub=true;
        for(int i=0; i<m; i++){
            int curr=b[i];
            boolean isFound=false;
            while(idx<n){
                if(a[idx++]==curr){
                    isFound=true;
                    break;
                }
            }
            if(!isFound){
                isSub=false;
                break;
            }
        }
        if(isSub){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }
        sc.close();
    }
}