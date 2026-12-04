package CodeForces.ICPC.DataTypes.Contest;

import java.util.Scanner;

public class F {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int ans=0;
        int fact=1;
        while(a>0 || b>0){
            int lg1=a&1;
            int lg2=b&1;
            if((lg1==0 && lg2==1) || (lg1==1 && lg2==0)){
                ans+=fact;
            }
            a>>=1;
            b>>=1;
            fact*=2;
        }
        System.out.println(ans);
        sc.close();
    }
}