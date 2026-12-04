package CodeForces.ICPC.DataTypes.Contest;

import java.util.Scanner;

public class H {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long k=sc.nextLong();
        long a=sc.nextLong();
        long ans=n*k;
        if(ans%a==0){
            if(ans/a<=2147483647){
                System.out.println("int");
            }else{
                System.out.println("long long");
            }
        }else{
            System.out.println("double");
        }
        sc.close();
    }
}