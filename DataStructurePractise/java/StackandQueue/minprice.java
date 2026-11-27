package DataStructurePractise.java.StackandQueue;

import java.util.Arrays;
import java.util.Stack;

public class minprice {
    public static void main(String[] args) {
        int[]prices={8,4,6,2,3};
        System.out.println(Arrays.toString(hey(prices)));
    }
    static int[] hey(int[]prices){
        Stack<Integer> stack=new Stack<>();

        int[]dis=new int[prices.length-1];

        for(int i=prices.length-1;i>=0;i--){
            while(!stack.isEmpty()){
                if(prices[i]<=prices[stack.peek()]){
                    stack.pop();
                }
                else{
                    dis[i]=prices[i]-prices[stack.peek()];
                }

            }
            stack.push(i);
        }
        return dis;
    }
}
