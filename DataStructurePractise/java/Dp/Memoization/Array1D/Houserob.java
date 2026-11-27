package DataStructurePractise.java.Dp.Memoization.Array1D;

import java.util.Arrays;

public class Houserob {
    public static void main(String[] args) {
        int[]nums={1, 2, 3, 1};
        int n=nums.length;
        int[]dp=new int[n];
        Arrays.fill(dp,-1);
        System.out.println(amount(nums,0,dp));
    }
    static int amount(int[]nums,int i,int[]dp){
        if(i>=nums.length) return 0;
        if(dp[i]!=-1)return dp[i];

        int take=nums[i]+amount(nums,i+2,dp);
        int skip=amount(nums,i+1,dp);

        dp[i]=Math.max(take,skip);
        return dp[i];
    }
}

// HOUSE ROB 2

//class Solution {
//    public int rob(int[] nums) {
//       int n=nums.length;
//       if(n==1) return nums[0];
//
//       //case 1 - dont rob last house
//       int[]dp=new int[n];
//       Arrays.fill(dp,-1);
//       int case1=amount(nums,0,dp,n-2);
//
//       //case 2 - dont rob 1st house
//       int[]dp2=new int[n];
//       Arrays.fill(dp2,-1);
//       int case2=amount(nums,1,dp2,n-1);
//
//       int ans= Math.max(case1,case2);
//       return ans;
//
//
//    }
//
//    public int amount(int[]nums,int i,int []dp,int end){
//       if(i > end) return 0;
//        if(dp[i]!=-1) return dp[i];
//
//        int take=nums[i]+amount(nums,i+2,dp,end);
//       int skip=amount(nums,i+1,dp,end);
//       dp[i]=Math.max(take,skip);
//        return dp[i];
//    }
//}
