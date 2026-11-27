package DataStructurePractise.java.array.medium;
import java.util.*;
//aka max subarray
//Input: nums = [2, 3, 5, -2, 7, -4]
//Output: 15

public class kadanes {
    static int maxSUbarray(int[]nums){
        int sum=0;
        int max=nums[0];
        for(int i=0;i<nums.length;i++) {
            sum += nums[i];
            if (sum < nums[i]) {
                sum = nums[i];
            }
             if (max<sum) {
                    max = Math.max(sum, max);
          }
        }
        return max;
    }
    public static void main(String[] args) {
        int[]nums={2, 3, 5, -2, 7, -4};
        System.out.println(maxSUbarray(nums));
    }
}
