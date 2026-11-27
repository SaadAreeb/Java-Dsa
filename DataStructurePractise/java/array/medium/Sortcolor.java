package DataStructurePractise.java.array.medium;

import java.util.Arrays;

public class Sortcolor {
    public static void main(String[] args){
        int[]nums={2,0,1};

        int start=0;
        int mid=0;
        int end= nums.length-1;
        while(mid<=end){

            if(nums[mid]==0){
                int temp=nums[mid];
                nums[mid]=nums[start];
                nums[start]=temp;

                start++;
                mid++;
            }
            else if (nums[mid]==1) {
                mid++;
            }
            else{
                int temp=nums[mid];
                nums[mid]=nums[end];
                nums[end]=temp;
                end--;
            }


        }
        System.out.println(Arrays.toString(nums));
    }
}
