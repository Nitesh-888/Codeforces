package CodeForces.ICPC.Arrays.Contest;

import java.util.Scanner;

public class G {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        int[] ans=new int[t];
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            boolean isOddN=false;
            if((n&1)==1) {
                ans[i]=-1;
                isOddN=true;
            }
            int[] arr=new int[n];
            int odd=0, even=0;
            for(int j=0; j<n; j++){
                arr[i]=sc.nextInt();
                if(isOddN) continue;
                if((arr[i]&1)==0){
                    even++;
                }else{
                    odd++;
                }
                if(j==n-1){
                    ans[i]=Math.abs(even-odd)/2;
                }
            }
        }
        for(int i=0; i<t; i++){
            System.out.println(ans[i]);
        }
        sc.close();
    }
}