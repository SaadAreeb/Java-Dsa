package DataStructurePractise.java.array.Hard;
import java.util.*;

//Given an integer array of size n, find all elements that
// appear more than ⌊ n/3 ⌋ times.

//Example 1:
//Input: nums = [3,2,3]
//Output: [3]

import java.util.ArrayList;

public class Majorityelement2 {
    public static void main(String[] args) {
        int[]nums={1};

        int n=nums.length/3;
        List<Integer>list=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        System.out.println(map);
        for(int i:map.keySet()){
            if(map.get(i)>n){
                list.add(i);
            }
//            else if(map.get(i)<n){
//                list.add(nums[i]);
//            }
        }
        System.out.println(list);
    }
}


