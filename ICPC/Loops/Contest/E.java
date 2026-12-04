package CodeForces.ICPC.Loops.Contest;


import java.util.Scanner;

public class E {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n = sc.nextLong();
        long row=n/4;
        long rem=n%4;
        if(row%2==0){
            System.out.println(row+" "+rem);
        }else{
            System.out.println(row+" "+(3-rem));
        }
    
        sc.close();
    }
}