package DataStructurePractise.java.BinarySearch;


//Input: nums = [-1,0,3,5,9,12], target = 9
//Output: 4
//Explanation: 9 exists in nums and its index is 4

public class bsearch {
    public static void main(String[] args) {
        int[] nums = {-1,0,3,5,9,12};
        int target = 0;

            int start = 0;
            int end = nums.length - 1;
            while (start < end) {
                int mid = start + (end - start) / 2;
                if (nums[mid]==target) {
                    System.out.println(mid);
                    return;
                }
                if(target>nums[mid]){
                    start=mid+1;

                }
                else{
                    end=mid-1;
                }

        }
        System.out.println(-1);
    }
}
