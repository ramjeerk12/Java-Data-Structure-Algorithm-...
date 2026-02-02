import java.util.*;
public class ClimbingStairs{
    public static int CountWays(int n){
        if(n==0) return 1;
        if(n < 0) return 0;
        return CountWays(n-1)+CountWays(n-2);
    }

    public static int CountWaysMemo(int n, int count[]){
          if(n==0) return 1;
          if(n < 0) return 0;
          if(count[n] != -1) return count[n];

          return count[n]= CountWaysMemo(n-1,count)+CountWaysMemo(n-2,count);
    }

    public static int CountWaysTab(int n){
        int dp[]= new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i= 2; i< n+1; i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];
    }


    public static void main(String args[]){
        int n= 5;
        for(int i = 0; i<= 5; i++){
            System.out.println(CountWays(i));
        }
        int count []= new int[n+1];
        Arrays.fill(count,-1);
        System.out.println(CountWaysMemo(n,count));
        System.out.println(CountWaysTab(n));

    }
    

}