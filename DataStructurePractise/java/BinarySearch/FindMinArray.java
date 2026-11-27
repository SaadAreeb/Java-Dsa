package DataStructurePractise.java.BinarySearch;

//153
//Input: nums = [3,4,5,1,2]
//Output: 1
//Explanation: The original array was [1,2,3,4,5] rotated 3 times.

public class FindMinArray {
    public static void main(String[] args) {
        int[] nums = {3,4,5,1,2};

        int start = 0;
        int end = nums.length -1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if(nums[mid]>nums[end]) {
                start=mid+1;
            }
            else{
                end=mid;
            }

        }
        System.out.println(nums[start]);
    }
}
