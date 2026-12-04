package CodeForces.ICPC.Function;
import java.util.Scanner;

public class N {
    public static void func(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=0; i<n; i++){
            int num=sc.nextInt();
            if(num==0){
                count++;
            }else{
                System.out.print(num+" ");
            }
        }
        for(int i=0; i<count; i++){
            System.out.print("0 ");
        }
        sc.close();
    }
}