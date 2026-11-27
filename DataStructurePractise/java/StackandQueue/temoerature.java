package DataStructurePractise.java.StackandQueue;

//Input: temperatures = [73,74,75,71,69,72,76,73]
//Output: [1,1,4,2,1,1,0,0]

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class temoerature {
    public static void main(String[] args) {

        Stack<Integer>stack=new Stack<>();

        int[]nums={73,74,75,71,69,72,76,73};
        int []days=new int[nums.length];

        for(int i=0;i< nums.length;i++){
            int current=nums[i];
            while(!stack.isEmpty()){
                int idx=stack.peek(); //0,1,2,3,4.....
                int topSTack=nums[idx];//73,74....

                if(topSTack<current){
                    days[idx]=i-idx;//1-0=73-74=1 store 1
                                    //2-1=74-75=1 store 1
                                    //3-2=invalid move until next is bigger
                    stack.pop();
                }else{
                    break;
                }

            }
stack.push(i);//pushing index not value
        }
        System.out.println(Arrays.toString(days));
    }
}
