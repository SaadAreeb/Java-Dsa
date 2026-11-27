package DataStructurePractise.java.array.medium;
import java.util.*;
//Input : nums = [2, 4, 5, -1, -3, -4]
//Output : [2, -1, 4, -3, 5, -4]

public class RearrangeArraybySign {
    static int[] reArrange(int[]nums){
        int[]rearranged=new int[nums.length];
        int positve=0;
        int negative=1;
        for(int i=0;i< nums.length;i++){
                 if(nums[i]<=0){
                     rearranged[negative]=nums[i];
                     negative+=2;
                     }
                 if(nums[i]>=0){
                     rearranged[positve]=nums[i];
                     positve+=2;
                }

        }
        return rearranged;
    }

    public static void main(String[] args) {
      int[]nums={2, 4, 5, -1, -3, -4};
        System.out.println(Arrays.toString(reArrange(nums)));
    }
}
