package DataStructurePractise.java.array.Hard;

import java.util.*;

public class ReversePair {
    public static void main(String[] args) {
        int[]nums={2,4,3,5,1};
        int count= 0;

        for(int start=0; start<nums.length; start++){
            for(int end=start+1;end< nums.length;end++){
              if(nums[start]>nums[end]){
                  int temp=nums[start];
                  nums[start]=nums[end];
                  nums[end]=temp;
                  count++;
              }
            }
        }
        System.out.println(count);
        System.out.println(Arrays.toString(nums));
    }
}
