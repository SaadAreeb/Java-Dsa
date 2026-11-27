package DataStructurePractise.java;

import java.util.*;

public class Checker {
    public static void main(String[] args) {
        int[]nums={1, 2, 3, 4};

        int pointer=0;
        int sum=0;
        int n= nums.length;

        for(;pointer<n;pointer++) {
            System.out.println("Pointer = "+nums[pointer]);
            int rightsum = 0;
            int leftsum = 0;

            for (int i = pointer + 1; i < n; i++) {
                rightsum += nums[i];
            }
            System.out.println();
            System.out.println("Right = "+rightsum);

            for (int i = pointer-1;i>=0;i--) {
                leftsum += nums[i];
            }
            System.out.println("Left = "+leftsum);
            System.out.println(leftsum+" > "+rightsum);

            if(leftsum>rightsum){
                sum+=nums[pointer];
            }
            System.out.println("Sum = "+sum);

        }
        if(sum==0){
            sum=-1;
        }
        System.out.println(sum);
    }
}


