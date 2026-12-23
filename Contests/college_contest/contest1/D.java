package Contests.college_contest.contest1;
import java.util.Scanner;

public class D {
    //D. Replace Character
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        StringBuilder ans=new StringBuilder();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            String s=sc.next();
            int[] freq=new int[26];
            for(int j=0; j<n; j++){
                freq[s.charAt(j)-'a']++;
            }

            int max=0;
            int min=1;
            int minVal=Integer.MAX_VALUE;
            for(int j=0; j<26; j++){
                if(freq[j]>=freq[max]){
                    max=j;
                }
                if(freq[j]>0 && freq[j]< minVal){
                    min=j;
                    minVal=freq[j];
                }
            }
            StringBuilder sb=new StringBuilder(s);
            for(int j=0; j<n; j++){
                char ch=s.charAt(j);
                if(ch==(char)(min+'a')){
                    sb.setCharAt(j, (char)(max+'a'));
                    ans.append(sb.toString() + "\n");
                    break;
                }
            }
        }
        System.out.print(ans);
        
        sc.close();
    }
}