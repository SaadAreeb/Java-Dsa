package DataStructurePractise.java.array.medium;

import java.util.Arrays;

//Input: nums = [1,2,3,4]
//Output: [24,12,8,6]
public class ProductofarrExceptself {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int[] result = new int[nums.length];

        result[0] = 1;
        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }


        int right = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            result[i] = result[i] * right;
            right = right * nums[i];

        }
        System.out.println(Arrays.toString(result));
    }
}
