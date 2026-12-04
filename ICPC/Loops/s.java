package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class s {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int st=Math.min(a, b)+1;
            int end=Math.max(a, b)-1;
            int sum=0;
            for(int j=st; j<=end; j++){
                if((j&1)==1){
                    sum+=j;
                }
            }
            System.out.println(sum);
        }
        sc.close();
    }
}