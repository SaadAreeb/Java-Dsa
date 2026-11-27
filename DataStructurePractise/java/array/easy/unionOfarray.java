package DataStructurePractise.java.array.easy;

import java.util.*;


//Input: nums1 = [1, 2, 3, 4, 5], nums2 = [1, 2, 7]
//
//Output: [1, 2, 3, 4, 5, 7]
public class unionOfarray {
    static int[]addArray(int[]a1,int[]a2){
        Set<Integer>set=new LinkedHashSet<>();
        for(int i:a1){
            set.add(i);
        }
        for(int i:a2){
            set.add(i);
        }
        int[]union=new int[set.size()];
        int i=0;
        for(int num:set){
            union[i++]=num;
        }
        return union;
    }


    public static void main(String[] args) {
        int[] a1={1, 2, 3, 4, 5};
        int[]a2={1, 2, 7};
        System.out.println(Arrays.toString(addArray(a1,a2)));
    }
}
