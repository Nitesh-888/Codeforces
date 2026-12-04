package CodeForces.ICPC.Arrays.Contest;

import java.util.Scanner;

public class A {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        boolean[] isSqu=new boolean[t];
        for(int i=0; i<t; i++){
            int l = sc.nextInt();
            int b = sc.nextInt();
            if(l==b){
                isSqu[i]=true;
            }else{
                isSqu[i]=false;
            }
        }
        for(int i=0; i<t; i++){
            if(isSqu[i]){
                System.out.println("Square");
            }else{
                System.out.println("Rectangle");
            }
            
        }
        sc.close();
    }
}