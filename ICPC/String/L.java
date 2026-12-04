package CodeForces.ICPC.String;

import java.util.Arrays;
import java.util.Scanner;

public class L {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        String s=sc.next();
        StringBuilder sb=new StringBuilder(s);
        for(int i=0; i<q; i++){
            String query=sc.next();
            switch (query){
                case "pop_back":
                    sb.deleteCharAt(n-1);
                    n--;
                    break;
                
                case "front":
                    System.out.println(sb.charAt(0));
                    break;
                
                case "back":
                    System.out.println(sb.charAt(n-1));
                    break;
                
                case "reverse":
                    int l=sc.nextInt()-1;
                    int r=sc.nextInt()-1;
                    int l1=Math.min(l, r);
                    int r1=Math.max(l, r);
                    while(r1>l1){
                        char temp=sb.charAt(r1);
                        sb.setCharAt(r1, sb.charAt(l1));
                        sb.setCharAt(l1, temp);
                        r1--;
                        l1++;
                    }
                    break;

                case "sort":
                    int a1=sc.nextInt()-1;
                    int a2=sc.nextInt()-1;
                    int a3=Math.min(a1, a2);
                    int a4=Math.max(a1, a2);
                    char[] chars=sb.toString().substring(a3, a4+1).toCharArray();
                    Arrays.sort(chars);
                    sb.replace(a3, a4+1, String.valueOf(chars));
                    break;
                
                case "print":
                    int x=sc.nextInt()-1;
                    System.out.println(sb.charAt(x));
                    break;
                
                case "substr":
                    int a=sc.nextInt()-1;
                    int b=sc.nextInt()-1;
                    int c=Math.min(a, b);
                    int d=Math.max(a, b);
                    System.out.println(sb.substring(c, d+1));
                    break;
                
                case "push_back":
                    String ch=sc.next();
                    sb.append(ch);
                    n++;
                    break;
            }

        }
        sc.close();
    }
}