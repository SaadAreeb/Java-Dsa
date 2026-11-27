package DataStructurePractise.java.array.medium;
import java.util.*;

//Input: nums = [1, 6, 2, 10, 3], target = 7
//Output: [0, 1]

public class twosum {
    static int[] sumIndices(int[]nums,int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int diff=target-nums[i];
            if (map.containsKey(diff)) {
                return new int[]{map.get(diff),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
// BRUTE FORCE
//        for(int i=0;i<nums.length;i++) {
//            for (int j =i+1; j < nums.length; j++) {
//                if (nums[i]+nums[j]==target){
//                    return new int[]{i,j};
//                   }
//                }
//            }
//        return new int[]{};
//        }
    public static void main(String[] args) {
        int[]nums={1, 6, 2, 10, 3};
        int target=7;
        System.out.println(Arrays.toString(sumIndices(nums,target)));
    }
}
