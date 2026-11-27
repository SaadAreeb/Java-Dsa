package DataStructurePractise.java.BinarySearch;

//Input: nums = [1,1,2,3,3,4,4,8,8]
//Output: 2

import java.util.HashMap;

public class SIbgleElment {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4, 4, 8, 8};
        System.out.println(search(nums));

    }
    static int search(int[]nums){
        int start=0;
        int end=nums.length-1;

        while(start<end){
            int mid=start+(end-start)/2;
            if(mid%2==1){
                mid--; //now mid is even
            }
            if(nums[mid]==nums[mid+1]){
                start=mid+2;
            }
            else{
                end=mid;
            }
        }
        return nums[start];
    }
}
