package CodeForces.ICPC.Function;
import java.util.Scanner;

public class K {
    public static void func(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=sc.nextInt()%n;
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            arr[(i+x)%n]=sc.nextInt();
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]);
            if(i!=n-1){
                System.out.print(" ");
            }
        }
        sc.close();
    }
}