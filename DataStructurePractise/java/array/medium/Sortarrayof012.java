package DataStructurePractise.java.array.medium;
import java.util.*;

//Input: nums = [2,0,2,1,1,0]
//Output: [0,0,1,1,2,2]

public class Sortarrayof012 {
    static int[] Arrange(int[]nums){
        for(int i=0;i< nums.length-1;i++){
            for(int j=i+1; j<nums.length;j++){
                if(nums[i]>nums[j]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
        }
        return nums;
    }
    public static void main(String[] args) {
        int[]nums={2,0,2,1,1,0};
        System.out.println(Arrays.toString(Arrange(nums)));
    }
}
