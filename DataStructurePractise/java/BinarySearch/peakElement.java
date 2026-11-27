package DataStructurePractise.java.BinarySearch;

//Input: nums = [1,2,1,3,5,6,4]
//Output: 5

import java.lang.reflect.Array;
import java.util.*;

public class peakElement {
    public static void main(String[] args) {
        int[]nums={1,2,1,3,5,6,4};
        System.out.println(peak(nums));

    }
    static int peak(int[]nums) {

        int start = 0;
        int end = nums.length - 1;
        int max = 0;

        while(start<=end){
            int mid  = start +(end-start)/2;
            if(nums[start]>max && nums[end]<nums[start]){
                max=nums[start];
            }
            if(nums[mid]==max){
                return mid;
            }
            if(nums[start]==nums[mid] && nums[mid]==nums[end]){
                start++;
                end--;
            }
            if(nums[start]<=nums[mid]){
                if(nums[start]<=max && max<nums[mid]){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
            else{
                if(nums[end]>=max && nums[mid]<max){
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
