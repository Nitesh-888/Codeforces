package Contests.Div_3_1140;

import java.util.*;

public class B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            HashMap<Integer, Integer> hm=new HashMap<>();
            for(int j=0; j<n; j++){
                int num=sc.nextInt();
                hm.put(num, j);
            }
            int currPos=0;
            long dis=0;
            for(int j=n; j>=1; j--){
                int desti=hm.get(j);
                dis+=Math.abs(desti-currPos);
                currPos=desti;
            }
            System.out.println(dis);
        }
        sc.close();
    }
}