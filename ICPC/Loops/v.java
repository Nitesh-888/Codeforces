package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class v {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int x=1;
        for(int i=0; i<n; i++){
            System.out.println(x++ + " " + x++ + " " + x++ + " " + "PUM");
            x++;
        }
        sc.close();
    }
}