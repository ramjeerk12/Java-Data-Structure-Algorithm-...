import java.util.*;
public class TargetSumSubset{
    //TC = O(n* sum);
    public static boolean targetSumSubsetTab(int arr[], int sum){
        int n= arr.length;
        boolean dp[][]= new boolean[n+1][sum+1];
        //i= items j= targetsum
        for(int i= 0; i< n+1; i++){
            dp[i][0]=true;
        }
        for(int i= 1; i< n+1; i++){
           for(int j=1; j< sum+1; j++){
                int v= arr[i-1];
                //include
                if(v <= j && dp[i-1][j-v]==true){
                    return true;
                }//exclude
                else if(dp[i-1][j] == true){
                    dp[i][j]= true;
                }
           }
        }
        
        return dp[n][sum];

    }

    public static void print(boolean dp[][]){
        for(boolean pt[]: dp){
            for(boolean it:pt){
                System.out.println(it+" ");
            }
            System.out.println();
        }
    }
    
    
    public static void main(String args[]){
        int arr[]= {4, 2, 7, 1, 3 };
        int sum = 10;
        System.out.println(targetSumSubsetTab(arr,sum));
        
    }
}