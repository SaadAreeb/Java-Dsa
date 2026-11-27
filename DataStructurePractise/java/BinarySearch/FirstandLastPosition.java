package DataStructurePractise.java.BinarySearch;


//Input: nums = [5,7,7,8,8,10], target = 8
//Output: [3,4]

import java.util.*;

public class FirstandLastPosition {
    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int f=first(nums,target);
        int s=second(nums,target);
        int[]ans={f,s};
        System.out.println(Arrays.toString(ans));


    }
    static int first(int[]nums,int target){
        int start=0;
        int end= nums.length-1;
        int ans=-1;


        while (start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                ans=mid;
                end=mid-1;// left se dekho
            }
            else if(nums[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;
    }
    static int second(int[]nums,int target){
        int start=0;
        int end= nums.length-1;
        int ans=-1;


        while (start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                ans=mid;
                start=mid+1;// right se dekho
            }
            else if(nums[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;
    }

}
