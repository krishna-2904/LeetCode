class Solution {
    public boolean hasValidPath(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        Boolean[][][] dp=new Boolean[n+1][m+1][m+n];
        if(grid[0][0]==')'&&grid[n-1][m-1]=='('){
            return false;
        }
         return helper(dp, n, m,grid,0,0,0);
    }
    boolean helper(Boolean[][][] dp,int n,int m,char[][] grid,int i,int j,int b){
        if(i>=n||j>=m) return false;
        if(grid[i][j]=='('){
            b++;
        }else{
            b--; 
        }
        if(b<0) return false;
        if(b>n-1+i+m-1+j) return false;
        if(i==n-1&&j==m-1) return b==0; 
        if(dp[i][j][b]!=null) return dp[i][j][b];
        boolean d=helper(dp,n,m,grid,i+1,j,b);
        boolean r=helper(dp,n,m,grid,i,j+1,b);
        return dp[i][j][b]=d||r;
    }
}