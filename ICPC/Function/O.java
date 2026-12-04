package CodeForces.ICPC.Function;
import java.util.Scanner;

public class O {
    public static boolean isPali(int n){
        String s=String.valueOf(n);
        int size=s.length();
        int i=0, j=size-1;
        while(j>i){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;

    }
    public static boolean isPrimes(int n){
        if(n<=1) return false;
        if(n<=3) return true;
        if(n%2==0 || n%3==0) return false;
        for(int i=5; i*i<=n; i+=6){
            if(n%i==0 || n%(i+2)==0) return false;
        }
        return true;
    }
    public static int countDiv(int n){
        int count=0;
        for(int i=1; i<=n; i++){
            if(n%i==0) count++;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int min=100;
        int max=1;
        int countPali=0;
        int countPrimes=0;
        int maxDiv=0;
        int maxDivNum=1;
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
            max=Math.max(max, arr[i]);
            min=Math.min(min, arr[i]);
            if(isPali(arr[i])){
                countPali++;
            }
            if(isPrimes(arr[i])){
                countPrimes++;
            }
            int currDiv=countDiv(arr[i]);
            if(maxDiv==currDiv){
                maxDivNum=Math.max(maxDivNum, arr[i]);
            }else if(maxDiv<currDiv){
                maxDiv=currDiv;
                maxDivNum=arr[i];
            }
        }
        System.out.println("The maximum number : "+max);
        System.out.println("The minimum number : "+min);
        System.out.println("The number of prime numbers : "+countPrimes);
        System.out.println("The number of palindrome numbers : "+countPali);
        System.out.println("The number that has the maximum number of divisors : "+maxDivNum);
        sc.close();
    }
}