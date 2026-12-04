package CodeForces.ICPC.String;

import java.util.Scanner;

public class G {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=0; i<n; i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                sb.append((char)(ch-32));
            }else if(ch>='A' && ch<='Z'){
                sb.append((char)(ch+32));
            }else{
                sb.append(" ");
            }
        }
        System.out.println(sb);
        sc.close();
    }
}