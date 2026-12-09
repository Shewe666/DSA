class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean visited[][] = new boolean[n][m];
        int ilands=0;
        for( int i=0;i<n ;i++){
            for(int j = 0 ;j<m ;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    dfs(i,j,visited,grid,n,m);
                    ilands++;
                }
            }
        }
        return ilands;
        
    }
    public void dfs(int row, int col, boolean[][]visited , char[][] grid , int n , int m ){
        //out of bound cases 
        if( row<0 || row >=n || col<0 || col>=m || grid[row][col] == '0' ||visited[row][col]){
            return;
        }
        visited[row][col]= true;
        int adj[][] = {
            {row-1,col},//up
            {row,col+1},//right
            {row,col-1},//left
            {row+1,col}//down
        };
        for( int neighbour[] : adj){
            dfs(neighbour[0],neighbour[1], visited, grid,n, m);
        }
    }
}