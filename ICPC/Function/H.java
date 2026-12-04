package CodeForces.ICPC.Function;
import java.util.Scanner;

public class H {
    public static void func(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            char ch=sc.next().charAt(0);
            for(int j=0; j<n; j++){
                System.out.print(ch);
                if(j!=n-1){
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
        sc.close();
    }
}