package DataStructurePractise.java.array.medium;

import java.util.Arrays;
import java.util.HashMap;

public class SubarraySumK {
    public static void main(String[] args) {
        int[]nums={9,4,20,3,10,5};
        int k=33;

        HashMap<Integer,Integer>map=new HashMap<>();
        int[]prefix=new int[nums.length];
        int count =0;
        prefix[0]=nums[0];

        for(int i=1;i< nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        for(int j=0;j<nums.length;j++){
            if(prefix[j]==k){
                count++;
            }
            int val=prefix[j]-k;
            if(map.containsKey(val)){
                count++;
            }
            map.put(prefix[j],map.getOrDefault(j,0)+1);
        }
        System.out.println(Arrays.toString(prefix));
        System.out.println(count);
    }
}

// int count=0;
//
//        for(int i=0;i<nums.length;i++){
//            int sum=0;
//            for(int j=i;j<nums.length;j++){
//                sum+=nums[j];
//                if(sum==k){
//                    count++;
//                }
//            }
//        }
//        return count;
