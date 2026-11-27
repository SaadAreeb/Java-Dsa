package DataStructurePractise.java.Recursion;

import java.util.Arrays;

public class reverseArray {
    public static void main(String[] args) {
        int[]nums={1,2,3,4,5};
        int i=0;
        int[]ans=reverse(nums,0, nums.length-1);
        System.out.println(Arrays.toString(ans));
    }
    static int[] reverse(int[]nums,int start,int end){
        if(start>=end){
            return nums;
        }
        int temp=nums[start];
        nums[start]=nums[end];
        nums[end]=temp;

        return reverse(nums,start+1,end-1);
    }


}
