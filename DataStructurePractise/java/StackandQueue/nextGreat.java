package DataStructurePractise.java.StackandQueue;
 //https://leetcode.com/problems/next-greater-element-i/

//Input: nums1 = [4,1,2], nums2 = [1,3,4,2]
//Output: [-1,3,-1]

import java.util.ArrayList;
import java.util.Arrays;

public class nextGreat {
    public static void main(String[] args) {

    int[] nums1 = {2,4};
    int[] nums2 = {1,2,3,4};

    int[] hey=new int[nums1.length];



    for(int i=0;i<nums1.length;i++){
        hey[i]=-1;
        for(int j=0;j< nums2.length;j++){
            if(nums1[i]==nums2[j]){
                for(int k=0;k< nums2.length;k++){
                    if(nums1[i]<nums2[k]){
                        hey[k]=nums2[k];
                        break;
                    }
                }
                break;
            }
        }
    }
        System.out.println(Arrays.toString(hey));
    }}

