package DataStructurePractise.java.Dp.Memoization.Array1D;

import java.util.Arrays;

public class mincostclimb {
    public static void main(String[] args) {
        int[]cost={1,100,1,1,1,100,1,1,100,1};
        int n=cost.length-1;
        int[]dp=new int[n];
        Arrays.fill(dp,-1);
        System.out.println(min(cost,n-1,dp));
    }
    static int min(int[]cost,int idx,int[]dp){
        if(idx==0 || idx==1) return cost[idx];
        if(dp[idx]!=-1) return dp[idx];

        return dp[idx]=cost[idx]+Math.min(min(cost,idx-1,dp),
                min(cost,idx-2,dp));
    }
}

// time complexity = O(n) , better than ecursion
