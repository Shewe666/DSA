class Solution {
    public int coinChange(int[] coins, int amount) {
        //top-down (memoization)
        int n = coins.length;
        int[][]dp = new int [n][amount+1];
        for(int i = 0 ; i<n ; i++){
            for(int j = 0;j<=amount;j++){
                dp[i][j]= -1;
            }
        }
         int res =recursion(coins,amount,n-1,dp);
        if(res==(int)(1e9)){
            return -1;
        }
        return res;
    }
    public int recursion(int[]coins, int amount,int index,int[][]dp){
        if(index==0){
            if(amount%coins[index]==0){
                dp[0][amount]=amount/coins[index];
                return dp[0][amount]; 
            }
            //if it is not divisible then return max value
            dp[0][amount]= (int)(1e9);
            return dp[0][amount];
        }
        if(dp[index][amount]!=-1){
            return dp[index][amount];
        }
        //pick no pick
        int pick =(int)(1e9);
        if(amount>=coins[index]){
            pick =1+recursion(coins,amount-coins[index],index,dp);
        }
        int noPick =0+ recursion(coins,amount,index-1,dp);

        dp[index][amount] =Math.min(pick,noPick);
        return dp[index][amount];
    }
}