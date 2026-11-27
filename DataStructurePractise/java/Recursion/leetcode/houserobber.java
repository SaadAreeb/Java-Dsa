package DataStructurePractise.java.Recursion.leetcode;

public class houserobber {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        System.out.println(maxRob(nums,0));
    }

    static int maxRob(int[] nums, int idx) {
        if(idx>=nums.length) return 0;
        int take=nums[idx]+maxRob(nums,idx+2);
        int skip=maxRob(nums,idx+1);
        return Math.max(take,skip);

    }
}
