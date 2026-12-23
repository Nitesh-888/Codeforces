package Contests.Edu_197_Div_2;

import java.util.HashSet;
import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            char prev=s.charAt(0);
            HashSet<String> hs=new HashSet<>();
            for(int j=1; j<=n; j++){
                char curr=s.charAt(j);
                if(curr==prev){
                    hs.add(s.substring(0, j)+s.substring(j+1));
                }
                prev=curr;
            }
            System.out.println(hs.size());
        }
        sc.close();
    }
}
