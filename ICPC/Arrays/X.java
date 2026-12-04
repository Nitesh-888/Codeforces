package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class X {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        char[][] arr=new char[n][m];
        for(int i=0; i<n; i++){
            String rowStr=sc.next();
            for(int j=0; j<m; j++){
                arr[i][j]=rowStr.charAt(j);
            }
        }

        int x=sc.nextInt()-1;
        int y=sc.nextInt()-1;
        boolean allnei=true;

        int[] dx={-1, -1, -1, 0, 1, 1, 1, 0};
        int[] dy={-1, 0, 1, 1, 1, 0, -1, -1};
        for(int i=0; i<8; i++){
            int nRow=dx[i]+x;
            int nCol=dy[i]+y;
            if(nRow>=0 && nCol>=0 && nRow<n && nCol<m){
                if(arr[nRow][nCol]!='x'){
                    allnei=false;
                    break;
                }
            }
        }
        if(allnei){
            System.out.print("yes");
        }else{
            System.out.print("no");
        }
        sc.close();
    }
}