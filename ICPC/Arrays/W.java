package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class W {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr=new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        // -------------------------------------------------
        int[][] inv=new int[n][m];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                inv[j][m-1-i]=arr[j][i];
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(inv[i][j]+" ");
            }
            System.out.println();
        }
        // /*
        for(int i=0; i<n; i++){
            for(int j=m-1; j>=0; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        // */
        sc.close();
    }
}