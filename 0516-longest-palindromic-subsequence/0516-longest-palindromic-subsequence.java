class Solution {
    public int longestPalindromeSubseq(String s) {
        // Memoization - > top down + shifting logic
        String rev= new StringBuilder(s).reverse().toString();
        int n = s.length();
        int m = rev.length();
        int dp[][] = new int[n+1][m+1];
        for( int i =0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return recursion(n,m,s,rev,dp);
    }
    public int recursion(int i , int j , String s, String rev,int[][]dp){
        //base case
        if(i==0||j==0){
            dp[i][j]=0;
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i-1)==rev.charAt(j-1)){
            return 1+ recursion(i-1,j-1,s,rev,dp);
        }
        else{
            int case1 = 0+  recursion(i-1,j,s,rev,dp);
            int case2 = 0+ recursion(i,j-1,s,rev,dp);
            dp[i][j]= Math.max(case1,case2);
        }
        return dp[i][j];
    }
}