package CodeForces.ICPC.Arrays;
/*
The problem statement says (N) can be up to (10^{6}) (1 million digits). 
A standard int can only hold up to 9–10 digits, and a long can hold up to 18–19 digits.
 A number with a million digits will completely overflow these types.
*/
import java.util.Scanner;

public class K {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        String str=sc.next();
        int sum=0;
        for(int i=0; i<n; i++){
            sum+=str.charAt(i)-'0';
        }
        System.out.print(sum);
        sc.close();
    }
}