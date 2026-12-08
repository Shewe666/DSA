class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int dp[][] = new int[n+1][m+1];
        for( int i =0;i< n+1 ;i++){
            Arrays.fill(dp[i],-1);
        }
        return recur(n-1,m-1,grid,dp);
    }
    public int recur(int i, int j , int [][] grid, int[][] dp){
        //base case 
        if(i==0 && j==0){
            return grid[i][j];
        }
        if(i<0 || j<0){
            return (int)(1e9);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int up = recur(i-1,j,grid,dp);
        int left = recur(i,j-1,grid,dp);
        int mini = Math.min(up,left);
        dp[i][j] = grid[i][j]+ mini;
        return dp[i][j];
    
    }
}
