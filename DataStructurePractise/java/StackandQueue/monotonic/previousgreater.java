package DataStructurePractise.java.StackandQueue.monotonic;

import java.util.Arrays;
import java.util.Stack;

public class previousgreater {
    public static void main(String[] args) {
        int[]nums={1,2,9,7,8,3};
        int []ans= new int[nums.length];
        Stack<Integer>stack=new Stack<>();

        for(int i=0;i<nums.length;i++){
            while(!stack.isEmpty() && nums[i]>nums[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                ans[i]=-1;
            }
            else{
                ans[i]=nums[stack.peek()];
            }
            stack.push(i);
        }
        System.out.println(Arrays.toString(ans));
    }
}
