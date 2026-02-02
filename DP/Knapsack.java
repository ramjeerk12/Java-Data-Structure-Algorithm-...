import java.util.*;
public class Knapsack{
    public static int Knapsack(int val[],int wt[], int w, int n){
        if(w==0 || n==0) return 0;
        if(wt[n-1] <= w){
            int ans1 =val[n-1]+ Knapsack(val,wt,w-wt[n-1], n-1);
            int ans2 = Knapsack(val, wt, w, n-1);
            return Math.max(ans1, ans2); 
        } else{
            return Knapsack(val, wt, w, n-1);
        }

    }

    public static int  KnapsackMemo(int val[], int wt[], int w, int n,int dp[][]){
        if(n==0 || w == 0) return 0;
        if(dp[n][w] != -1) return dp[n][w];

        if(wt[n-1] <= w){
            int ans1 =val[n-1]+ KnapsackMemo(val, wt, w-wt[n-1],n-1, dp);
            int ans2 =  KnapsackMemo(val, wt, w, n-1, dp);
            return dp[n][w] = Math.max(ans1, ans2);
        } else{
            return dp[n][w]=  KnapsackMemo(val,wt,w,n-1,dp);
        }

    }

    public static int KnapsackTab(int val[], int wt[], int w, int n){
        int dp[][]= new int[n+1][w+1];
        for(int i= 0; i< dp.length; i++){
            dp[i][0]= 0;
        }
        for(int j= 0; j< dp[0].length; j++){
            dp[0][j]=0;
        }
        for(int i= 1; i< n+1; i++){
            for(int j= 1; j< w+1; j++){
                int v= val[i-1];
                int W= wt[i-1];
                if(W<= j){
                    int incProfit = v+dp[i-1][j-W];
                    int exProfit = dp[i-1][j];
                    dp[i][j]= Math.max(incProfit, exProfit);
                }else{
                    dp[i][j]= dp[i-1][j];
                }
            }
        }
        return dp[n][w];
    }
    public static void main(String args[]){
        int val[]= {1,1};
        int wt[] = {2,1};
        int w = 3;
        int n =val.length;
        System.out.println(Knapsack(val, wt, w,n ));
        int dp[][]= new int[n+1][w+1];
        for(int i= 0; i< n+1; i++){
            for(int j= 0; j< w+1; j++){
                dp[i][j]= -1;
            }
        }
        int ans = KnapsackMemo(val,wt,w,n,dp);
        int result = KnapsackTab(val, wt,w,n);
        System.out.println(ans);
        System.out.println(result);
    }
    
}