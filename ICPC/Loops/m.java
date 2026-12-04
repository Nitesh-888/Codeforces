package CodeForces.ICPC.Loops;

import java.util.Scanner;

public class m {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int count=0;
        for(int i=a; i<=b; i++){
            int n=i;
            boolean isLucky = true;
            while(n>0){
                int lg=n%10;
                if(lg!=4 && lg!=7){
                    isLucky=false;
                    break;
                }
                n/=10;
            }
            if(isLucky) {
                System.out.print(i + " ");
                count++;
            }
        }
        if(count==0){
            System.out.println(-1);
        }
        sc.close();
    }
}