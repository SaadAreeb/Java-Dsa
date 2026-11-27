package DataStructurePractise.java.array.easy;
import java.util.*;

//Given an array nums of size n and an integer k, find the length of the longest
// sub-array that sums to k. If no such sub-array exists, return 0.
//
//Example 1
//Input: nums = [10, 5, 2, 7, 1, 9],  k=15
//Output: 4

public class LongestSubarray {
    static int Sum(int[]nums,int k){
        int maxLen=0;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j< nums.length;j++) {
                sum += nums[j];
                if (sum == k) {
                    int len = j - i + 1;
                    maxLen = Math.max(maxLen, len);
                }
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[]nums={10, 5, 2, 7, 1, 9};
        int k=15;
        System.out.println(Sum(nums,k));
    }
}
