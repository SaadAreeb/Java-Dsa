package delloite;
import java.util.*;

import java.util.*;

public class KthLArgest {
    public static void main(String[] args) {

        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;

        Stack<Integer> stack = new Stack<>();

        while(k != 0) {

            int max = Integer.MIN_VALUE;
            int maxIndex = -1;

            for(int i = 0; i < nums.length; i++) {
                if(nums[i] > max) {
                    max = nums[i];
                    maxIndex = i;
                }
            }

            stack.push(max);

            nums[maxIndex] = Integer.MIN_VALUE;

            k--;
        }

        System.out.println(stack.peek());
    }
}