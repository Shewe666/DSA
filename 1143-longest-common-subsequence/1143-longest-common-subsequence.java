class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        //tabulation
        int n = text1.length();
        int m = text2.length();
        int dp[][] = new int[n+1][m+1]; //shifting logic 
        //base case
        for(int i =0;i<n+1;i++){
            dp[i][0]=0;
        }
        for(int  j=0;j<m+1;j++){
            dp[0][j]=0;
        }
        //main 
        for(int i =1;i<=n;i++){
            for(int j =1;j<=m;j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j]= 1+ dp[i-1][j-1];
                }else{
                    int case1 = 0+ dp[i][j-1];
                    int case2 = 0+ dp[i-1][j];
                    dp[i][j]= Math.max(case1, case2);
                }
            }
          
        }
        // print(dp);
          return dp[n][m];
    }
    // public void print(int[][]dp){
    //     int n = dp.length;
    //     int m = dp[0].length;
    //     for( int i =0;i<n;i++){
    //         for( int j = 0;j<m ;j++){
    //             System.out.print(dp[i][j]+",");
    //         }
    //         System.out.println();
    //     }
    // }
}

    
