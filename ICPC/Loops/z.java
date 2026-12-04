package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class z {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int k = sc.nextInt();
        int s = sc.nextInt();
        int count=0;
        //brute force
        for(int a=0; a<=k; a++){
            for(int b=0; b<=k; b++){
                for(int c=0; c<=k; c++){
                    if(a+b+c==s){
                        count++;
                    }
                }
            }
        }

        //optimized
        for(int a=0; a<=k; a++){
            for(int b=0; b<=k; b++){
                int c=s-a-b;
                if(c>=0 && c<=k){
                    count++;
                }
            }
        }
        System.out.println(count);
        sc.close();
    }
}