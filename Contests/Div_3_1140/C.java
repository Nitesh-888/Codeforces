package Contests.Div_3_1140;

import java.util.*;

public class C {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            long n=sc.nextLong();
            long x=sc.nextLong();
            long prev=-1;
            StringBuilder sb=new StringBuilder();
            boolean isPoss=true;
            for(int j=0; j<n; j++){
                long num=sc.nextLong();
                if(!isPoss) continue;
                if(j==0){
                    sb.append("-");
                    prev=num;
                }else{
                    if(prev>num){
                        long add=num+x;
                        long mul=num*x;
                        if(add<mul){
                            if(add>=prev){
                                sb.append("+");
                                prev=num+x;
                            }else if(mul>=prev){
                                sb.append("*");
                                prev=num*x;
                            }else{
                                sb.setLength(0);
                                sb.append("-1");
                                isPoss=false;
                            }
                            
                        }else{
                            if(mul>=prev){
                                sb.append("*");
                                prev=num*x;
                            }else if(add>=prev){
                                sb.append("+");
                                prev=num+x;
                            }else{
                                sb.setLength(0);
                                sb.append("-1");
                                isPoss=false;
                            }

                        }
                    }else{
                        sb.append("-");
                        prev=num;
                    }
                }
            }
            System.out.println(sb);
        }
        sc.close();
    }
}