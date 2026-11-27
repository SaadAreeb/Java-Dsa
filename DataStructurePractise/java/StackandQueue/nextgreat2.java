package DataStructurePractise.java.StackandQueue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class nextgreat2 {
    public static void main(String[] args) {
      int[]nums={1,2,3,4,3};  //[2,3,4,-1,4]
        System.out.println(Arrays.toString(greater(nums)));

    }
    static int[] greater(int[]nums){
        int [] ans=new int [nums.length];
        Stack<Integer>stack=new Stack<>();
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i = 2 * nums.length - 1; i >= 0; i--){
            int index = i % nums.length;

            while(!stack.isEmpty() && stack.peek()<=nums[index] ){
                stack.pop();
            }
            if(stack.isEmpty()){
                ans[index]=-1;
            }
            else{
                ans[index]=stack.peek();
            }
            stack.push(nums[index]);
        }

        return ans;
    }
}
