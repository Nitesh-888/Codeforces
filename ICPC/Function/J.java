package CodeForces.ICPC.Function;
import java.util.Scanner;

public class J {
    public static void avg(double[] arr){
        double sum=0;
        int n=arr.length;
        for(int i=0; i<n; i++){
            sum+=arr[i];
        }
        System.out.print(sum/n);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        double[] arr=new double[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextDouble();
        }
        avg(arr);
        sc.close();
    }
}