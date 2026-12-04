package CodeForces.ICPC.Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class L {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T = sc.nextInt();
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0; i<T; i++){
            int n = sc.nextInt();
            ArrayList<Integer> temp=new ArrayList<>();
            int[] arr=new int[n];
            for(int j=0; j<n; j++){
                arr[j]=sc.nextInt();
            }
            for(int a=0; a<n; a++){
                int max=Integer.MIN_VALUE;
                for(int b=a; b<n; b++){
                    max=Math.max(max, arr[b]);
                    temp.add(max);
                }
            }
            ans.add(temp);
        }
        for(int i=0; i<T; i++){
            ArrayList<Integer> curr=ans.get(i);
            for(int j=0; j<curr.size(); j++){
                System.out.print(curr.get(j)+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}