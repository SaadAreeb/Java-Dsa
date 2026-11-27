package DataStructurePractise.java.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class dryrun {
    public static void main(String[] args) {
        int[]nums={2, 4, 5, -1, -3, -4};
        int[]rearranged=new int[nums.length];
        int positve=0;
        int negative=1;
        for(int i=0;i< nums.length;i++){
            if(nums[i]<=0){
                rearranged[negative]=nums[i];
                System.out.println("Negative val = "+rearranged[negative]);
                negative+=2;
                System.out.println("incremented negative ="+negative);
                System.out.println(Arrays.toString(rearranged));
            }
            if(nums[i]>=0){
                rearranged[positve]=nums[i];
                System.out.println("Positive val = "+rearranged[positve]);
                positve+=2;
                System.out.println("incremented Positive = "+positve);
                System.out.println(Arrays.toString(rearranged));
            }

        }
        System.out.println(Arrays.toString(rearranged));
    }
}
