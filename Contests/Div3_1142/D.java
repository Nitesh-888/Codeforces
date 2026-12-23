package Contests.Div3_1142;

import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder ans=new StringBuilder();
        while (t-->0) {
            int n=sc.nextInt();
            int k=sc.nextInt();
            String s=sc.next();
            int len=0;
            int prefO=0;
            int lastL=s.lastIndexOf('l');
            for(int i=0; i<=n-2; i++){
                char ch=s.charAt(i);
                if(i>0){
                    int costW=(ch=='w')?0:1;
                    int costL=(i<lastL)?0:1;
                    int rem=k-costL-costW;
                    if(rem>=0){
                        int oCount=Math.min(i, prefO+rem);
                        if(oCount>=1){
                            len=Math.max(len, oCount+2);
                        }
                    }
                }
                if(ch=='o') prefO++;
            }
            ans.append(len+"\n");
        }
        System.out.print(ans);
        sc.close();
    }
}
