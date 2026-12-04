package CodeForces.ICPC.Loops.Contest;

import java.util.Scanner;

public class B {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i==n/2 && j==n/2){
                    System.out.print("X");
                    continue;
                }
                if(j==i){
                    System.out.print("\\");
                }else if(j==n-1-i){
                    System.out.print("/");
                }else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
        sc.close();
    }
} 
