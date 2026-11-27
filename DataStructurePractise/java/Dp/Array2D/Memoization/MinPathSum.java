package DataStructurePractise.java.Dp.Array2D.Memoization;

public class MinPathSum {
    public static void main(String[] args) {
        int[][]grid={{1,3,1},
                {1,5,1},
                {4,2,1}
        };
        int m=grid.length;
        int n=grid[0].length;
        int[][]dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }

        System.out.println(min(grid,0,0,m,n,dp));
    }
    static int min(int[][]grid,int row,int col,int m,int n,int[][]dp){
        if(row>=m || col>=n) return Integer.MAX_VALUE;
        if(row==m-1 && col==n-1) return grid[row][col];
        if(dp[row][col]!=-1) return dp[row][col];

        int right=min(grid,row,col+1,m,n,dp);
        int down=min(grid,row+1,col,m,n,dp);

        dp[row][col]= grid[row][col]+Math.min(right,down);
        return dp[row][col];
    }

}
