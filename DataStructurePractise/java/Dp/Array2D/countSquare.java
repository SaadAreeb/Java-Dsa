package DataStructurePractise.java.Dp.Array2D;

public class countSquare {
    public static void main(String[] args) {
        int[][]nums={{0, 1, 1, 1},
                    {1, 1, 1, 1},
                    {0, 1, 1, 1}};
        int m=nums.length;
        int n=nums[0].length;
        int[][]dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
               count+=square(nums,m,n,i,j,dp);
            }
        }

        System.out.println(count);
    }
    static int square(int[][]nums,int m,int n,int row,int col,int[][]dp){
        if(row<0 || col<0) return 0;
        if(nums[row][col]==0) return 0;
        if(dp[row][col]!=-1) return dp[row][col];


        int right=square(nums,m,n,row-1,col,dp);
                int left=square(nums,m,n,row,col-1,dp);
                        int diag=square(nums,m,n,row-1,col-1,dp);

                dp[row][col]=1+Math.min(right,Math.min(left,diag));
                    return dp[row][col];
    }
}
