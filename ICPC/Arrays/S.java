package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class S {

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
        int x=sc.nextInt();
        boolean isFound=false;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j]==x){
                    isFound=true;
                    break;
                }
            }
        }
        if(isFound){
            System.out.print("will not take number");
        }else{
            System.out.print("will take number");
        }
        sc.close();
    }
}