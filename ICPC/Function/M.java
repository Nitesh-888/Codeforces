package CodeForces.ICPC.Function;
import java.util.Scanner;

public class M {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean[] isExist1=new boolean[1001];
        boolean[] isExist2=new boolean[1001];
        int count=0;
        for(int i=0; i<n; i++){
            int num=sc.nextInt();
            if(num>=0){
                if(!isExist1[num]){
                    isExist1[num]=true;
                    count++;
                }
            }else{
                num=Math.abs(num);
                if(!isExist2[num]){
                    isExist2[num]=true;
                    count++;
                }
            }
        }
        System.out.print(count);
        sc.close();
    }
}