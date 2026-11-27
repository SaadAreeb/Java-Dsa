package DataStructurePractise.java.Cognizant;

import java.util.Arrays;

public class leftRotate {
    public static void main(String[] args) {
        int input = 5;
        int shift = 2;

        int[] nums = new int[input];
        Arrays.fill(nums, 1);
        for (int i = 0; i < input; i++) {
            nums[i] += i;
        }
        shift=shift%input;

        int[] rotated = new int[input];
        for(int i=0;i<input;i++){
            rotated[i]=nums[(i+shift)%input];
        }
        System.out.println(Arrays.toString(rotated));
    }
}
