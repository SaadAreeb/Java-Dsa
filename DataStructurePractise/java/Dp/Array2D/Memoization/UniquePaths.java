package DataStructurePractise.java.Dp.Array2D.Memoization;


public class UniquePaths {
    public static void main(String[] args) {
        int m=3;
        int n=2;
        int[][]dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println(path(m,n,0,0,dp));
    }
    static int path(int m,int n,int row,int col,int[][]dp){
        if(row>=m || col>=n) return 0;
        if(row==m-1 || col==n-1) return 1;
        if(dp[row][col]!=-1) return dp[row][col];

        int right=path(m,n,row,col+1,dp);
        int down=path(m,n,row+1,col,dp);
        dp[row][col]=right+down;
        return dp[row][col];
    }
}

