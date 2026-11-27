package DataStructurePractise.java.array.easy;
import java.util.*;

//Input: nums = [4,1,2,1,2]
//Output: 4

public class Singlenum {
    static int single(int[]nums){
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i:nums){
                map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i:map.keySet()){
            if(map.get(i)==1){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[]nums={4,1,2,1,2};
        System.out.println(single(nums));
    }
}
