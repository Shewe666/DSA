class Solution {
    public int change(int amount, int[] coins) {
        //memoization:
        int n =  coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i =0 ;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int res = recur(amount,coins,n-1,dp);
        return res;
    }
    public int recur(int amount, int[]coins, int index,int[][]dp){
        //base case
        if(amount == 0){
            return 1;
        }
        if(index==0){
            if(amount%coins[index]==0){
                dp[index][amount]=1;
                return dp[index][amount];
            }
            else{
                dp[index][amount]=0;
                return dp[index][amount];
            }
        }
        if(dp[index][amount]!=-1){
            return dp[index][amount];
        }

        //pick no pick
        int pick = 0;
        if(amount>=coins[index]){
            pick= recur(amount-coins[index],coins,index,dp);//in coin change 2 we need not to writw +1 as we are calculating the totl combination not the minnimum number of coins that are required
        }
        int noPick=recur(amount,coins,index-1,dp);

        dp[index][amount]=pick+noPick;
        return dp[index][amount];
    }
}