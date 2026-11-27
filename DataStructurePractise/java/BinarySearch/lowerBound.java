package DataStructurePractise.java.BinarySearch;

//Input : nums= [3,5,8,15,19], x = 9
//Output: 3
//Explanation:
//Index 3 is the smallest index such that arr[3] >= x.

import java.util.Arrays;

public class lowerBound {
    public static void main(String[] args) {
        int[]nums={1,2,2,3};
        int x=2;
        System.out.println(bsearch(nums,x));
    }
    static int bsearch(int[]nums,int x){
        for(int i=0;i<nums.length;i++){
            if(x<= nums[i]){
                return i;
            }
        }
        return -1;
    }
}
