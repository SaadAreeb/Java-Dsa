package DataStructurePractise.java.Dp;

public class twod {
    public static void main(String[] args) {
        //Input: cost = [1,100,1,1,1,100,1,1,100,1]
        //Output: 6
        int[]cost={1,100,1,1,1,100,1,1,100,1};
        int n= cost.length;
        System.out.println(min(cost,n-1));
    }
    static int min(int[]cost,int idx){
        if(idx==0 || idx==1) return cost[idx];
       return cost[idx]+Math.min(min(cost,idx-1),min(cost,idx-2));
    }
}
//class Solution {
//    public int minCostClimbingStairs(int[] cost) {
//        int n=cost.length;
//        int [] dp=new int[n];
//        Arrays.fill(dp,-1);
//        return Math.min(min(cost,n-1,dp),min(cost,n-2,dp));
//    }
//    public int min(int[]cost,int idx,int[]dp){
//     if(idx==0 || idx==1) return cost[idx];
//     if(dp[idx]!=-1) return dp[idx];
//     return dp[idx]=cost[idx]+Math.min(min(cost,idx-1,dp),min(cost,idx-2,dp));
//    }
//}
