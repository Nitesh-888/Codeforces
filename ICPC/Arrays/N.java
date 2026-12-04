package CodeForces.ICPC.Arrays;

import java.util.Scanner;

public class N {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        String str=sc.next();
        boolean isFollow=true;
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            if((i==a && ch!='-') || (i!=a && !(ch>='0' && ch<='9'))){
                isFollow=false;
                break;
            }
        }
        if(isFollow){
            System.out.print("Yes");
        }else{
            System.out.print("No");
        }
        sc.close();
    }
}