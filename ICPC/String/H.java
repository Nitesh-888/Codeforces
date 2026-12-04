package CodeForces.ICPC.String;

import java.util.Scanner;

public class H {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            String s=sc.next();
            int n=s.length();
            boolean isGood=false;
            for(int j=0; j<n-2; j++){
                char ch1=s.charAt(j);
                char ch2=s.charAt(j+1);
                char ch3=s.charAt(j+2);
                if((ch1=='0' && ch2=='1' && ch3=='0') || (ch1=='1' && ch2=='0' && ch3=='1')){
                    isGood=true;
                    break;
                }
            }
            if(isGood){
                System.out.println("Good");
            }else{
                System.out.println("Bad");
            }
        }
        sc.close();
    }
}