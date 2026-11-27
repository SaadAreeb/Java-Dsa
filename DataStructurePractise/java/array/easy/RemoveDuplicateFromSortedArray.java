package DataStructurePractise.java.array.easy;
//Input: nums = [0,0,1,1,1,2,2,3,3,4]
//Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]

import java.util.HashMap;
import java.util.HashSet;

public class RemoveDuplicateFromSortedArray {
    public static void main(String[] args) {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int start = 0;

        for(int side=1;side< nums.length;side++){
            if(nums[side]!=nums[start]){
               start++;

               nums[start]=nums[side];
                System.out.println(nums[start]);
            }
        }
        System.out.println(start+1);

    }
}
