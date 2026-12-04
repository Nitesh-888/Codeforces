package CodeForces.ICPC.Function;
import java.util.Scanner;

public class I {
    public static void func(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=sc.nextInt()-1;
        int y=sc.nextInt()-1;
        int[][] mat=new int[n][n];
        for(int i=0; i<n; i++){
            int a=i;
            if(i==y) a=x;
            if(i==x) a=y;
            for(int j=0; j<n; j++){
                int b=j;
                if(j==x) b=y;
                if(j==y) b=x;
                mat[a][b]=sc.nextInt();
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print(mat[i][j]);
                if(j!=n-1){
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}