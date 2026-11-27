package DataStructurePractise.java.Sorting;

import java.util.Arrays;

public class Bubblesort {
    public static void main(String[] args) {
        int[]nums={7, 12, 9, 11, 3};

        for(int j=0;j<nums.length-1;j++) {
            for (int i = 0; i < nums.length-1-j; i++) {
                    if (nums[i] > nums[i+1]) {
                        int temp = nums[i];
                        nums[i] = nums[i+1];
                        nums[i+1] = temp;
                    }
            }
        }
        System.out.println(Arrays.toString(nums));
    }
}
