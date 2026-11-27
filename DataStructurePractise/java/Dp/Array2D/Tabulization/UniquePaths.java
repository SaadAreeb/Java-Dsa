package DataStructurePractise.java.Dp.Array2D.Tabulization;

import java.util.Arrays;

public class UniquePaths {
    public static void main(String[] args) {
        int m=3;
        int n=2;
        int[][]dp=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0 || j==0) dp[i][j]=1;
                else dp[i][j]=dp[i][j-1]+dp[i-1][j];
            }
        }
        System.out.println(dp[m-1][n-1]);
    }
}
