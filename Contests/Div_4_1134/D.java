package Contests.Div_4_1134;

import java.util.Scanner;

public class D {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t = sc.nextInt();
        int[] ans=new int[t];
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            int st=0, end=n-1;
            boolean[] active=new boolean[26];
            while(end > st){
                int x=s.charAt(st)-'a';
                int y=s.charAt(end)-'a';
                int min=Math.min(x, y);
                int max=Math.max(x, y);
                for(int j=min; j<max; j++){
                    active[j]=true;
                }
                st++;
                end--;
            }
            int count=0;
            for(int j=0; j<26; j++){
                if(active[j]){
                    count++;
                }
            }
            ans[i]=count;
        }
        for(int j=0; j<t; j++){
            System.out.println(ans[j]);
        }
        sc.close();
    }
}