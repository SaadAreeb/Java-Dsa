package DataStructurePractise.java.array.medium;
import java.util.*;

//Input: nums = [2,2,1,1,1,2,2]
//Output: 2

public class MjorityElement {
    static int Majority(int[]nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i:nums){
                map.put(i, map.getOrDefault(i,0)+1);
    }
        for(int i:map.keySet()){
            if(map.get(i)> nums.length/2){
                return i;
            }
        }
        return -1;
    }

    //    BRUTE FORCE
//        int count=0;
//for(int i=0;i<nums.length-1;i++){
//    for(int j=i+1;j<nums.length;j++){
//        if(nums[i]==nums[j]){
//            count++;
//            return nums[i];
//        }
//    }
//}
//return -1;


    public static void main(String[] args) {
        int[]nums={2,2,1,1,1,2,2};
        System.out.println(Majority(nums));
    }
}
