class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        //memoization
        int n = text1.length();
        int m = text2.length();
        int dp[][] = new int[n][m]; 
        for(int i =0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return recursion(n-1,m-1, text1,text2,dp);
    }
    public int recursion(int i, int j ,String text1, String text2 , int[][]dp){
        //base case 
        if(i<0 || j<0){
            return 0;
        }
        
        // main
        if(text1.charAt(i)==text2.charAt(j)){
            dp[i][j] = 1+ recursion(i-1,j-1,text1,text2,dp);
            return dp[i][j];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int iIncrease = 0+ recursion(i-1,j,text1,text2,dp);
        int jIncrease = 0+ recursion(i,j-1,text1,text2,dp);
        dp[i][j] =  Math.max(iIncrease, jIncrease);
        return dp[i][j];

        

    }
}