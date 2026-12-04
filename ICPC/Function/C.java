package CodeForces.ICPC.Function;
import java.util.Scanner;

public class C {
    public static boolean isOdd(int n){
        return (n&1)==1;
    }
    public static boolean isBinPali(int n){
        StringBuilder sb=new StringBuilder();
        while(n>0){
            sb.append(n%2);
            n/=2;
        }
        int st=0, end=sb.length()-1;
        while(end>st){
            if(sb.charAt(st++)!=sb.charAt(end--)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(isOdd(n) && isBinPali(n)){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }
        sc.close();
    }
}