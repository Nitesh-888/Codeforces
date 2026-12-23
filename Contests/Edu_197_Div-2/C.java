package Contests.Edu_197_Div_2;

import java.util.HashMap;
import java.util.Scanner;

public class C {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0; i<t; i++){
            int n=sc.nextInt();
            int[] arr=new int[n];
            HashMap<Integer, Integer> hm=new HashMap<>();
            int st=0;
            int count=0;
            for(int j=0; j<n; j++){
                arr[j]=sc.nextInt();
                if(j==0){
                    st=j;
                }else{
                    if(arr[j]==arr[st]){
                        count++;
                    }
                    if(hm.containsKey(arr[j])){
                        int end=hm.get(arr[j]);
                        for(int k=st+1; k<=end; k++){
                            hm.remove(arr[k]);
                        }
                        count++;
                        st=end;
                    }
                    
                    hm.put(arr[j], j);
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}
