class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        //memoization 
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int dp[][] = new int[m+1][n+1];
        for( int i=0;i<m+1;i++){
            for(int j=0;j<n+1;j++){
                Arrays.fill(dp[i],-1);
            }
        }
        return memo(m,n,dp,obstacleGrid);
    }
    public int memo(int m , int n , int[][]dp,int[][] obstacleGrid){

        //invalid base case -1
        if(m==0 || n ==0 || obstacleGrid[m-1][n-1]==1){
            dp[m][n]=0;
            return 0;
        }
        //valid base case:
        if(m==1 && n ==1){
            dp[m][n]=1;
            return 1;
        }
        if(dp[m][n]!=-1){
            return dp[m][n];
        }
        int ways = memo(m-1,n,dp,obstacleGrid) + memo(m,n-1,dp,obstacleGrid);
        dp[m][n] = ways;
        return dp[m][n];
    }
}