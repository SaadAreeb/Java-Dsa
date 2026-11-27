package DataStructurePractise.java.BinarySearch;

//Input: nums = [4,5,6,7,0,1,2], target = 0
//Output: 4

import java.util.Arrays;

public class SearchInRotated {
    public static void main(String[] args) {
        int[]nums={4,5,6,7,8,1,2,3};
        int target=8;
        System.out.println(result(nums,target));
    }

    static int result(int[]nums,int target){

        int start=0;
        int end=nums.length-1;

        while(start<=end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if(nums[start]==nums[mid] && nums[mid]==nums[end]){
                start++;
                end--;
            }
            if (nums[mid] >= nums[start]) {
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            else{

                    if(target > nums[mid] && target<=nums[end]){
                        start=mid+1;
                    }
                    else{
                        end=mid-1;
                }
            }
        }
return -1;
    }
}


