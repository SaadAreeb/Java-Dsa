package DataStructurePractise.java.Greedy;

import java.util.Arrays;

public class lemonExchange {
    public static void main(String[] args) {
        int[]nums={10,20};
        boolean hello=false;

        int five=0;
        int ten=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==5){
                five++;
            }
            else if(nums[i]==10) {
                if (five != 0) {
                    five--;
                    ten++;
                }
                else {
                    System.out.println(false);
                }
            }
            else{
                if(nums[i]==20){
                    if(five!=0 && ten!=0){
                        five--;
                        ten--;
                    }
                    else if(five>=3){
                        five-=3;
                    }
                    else{
                        System.out.println(false);
                    }
                }
            }

        }
        System.out.println(true);
    }
}
