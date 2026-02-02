import java.util.*;
public class Fibbonacci{
    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }

    public static int fibMemo(int n, int fib[]){
        if(n==0 || n==1) return n;
        if(fib[n] != 0) return fib[n];
        
        fib[n]= fibMemo(n-1,fib)+fibMemo(n-2,fib);
        System.out.println(fib[n]);
        return fib[n];
    }

    public static int fibTab(int n){
        int dp[]= new int[n+1];
        dp[0]=0;
        dp[1]= 1;
        for(int i=2; i<=n; i++){
            dp[i]= dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    public static void main(String args[]){
        int n= 7;
        System.out.println(fib(7));
        int fib[]= new int[n+1];
        Arrays.fill(fib,0);
        int x=fibMemo(n,fib);
        System.out.println(x);
        int y = fibTab(n);
        System.out.println("final "+y);

    }
}