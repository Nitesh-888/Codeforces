package CodeForces.ICPC.String;

import java.util.Scanner;

public class J {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=s.length();
        int[] freq=new int[26];
        for(int i=0; i<n; i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0; i<26; i++){
            int curr=freq[i];
            if(curr>0){
                System.out.println((char)(i+'a')+" : "+curr);
            }
        }
        sc.close();
    }
}