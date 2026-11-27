package Cognizant;

//You have a lift in your society that can accommodate a maximum weight of X units.
//The weights of the people planning to use the lift are given in an integer array A of
//size N. Your task is to find and return an integer value representing the maximum
//number of people that can use the lift together without exceeding its weight capacity.
//Input Specification:
// input1: An integer N representing the number of people planning to use the lift
// input2: An integer X representing the maximum weight capacity of the lift
// input3: An integer array A containing the weights of the people planning to use
//the lift
//Output Specification:
//Return an integer value representing the maximum number of people that can use
//the lift together without exceeding its weight capacity.
//Example:
//input1: 3
//input2: 9
//input3: [5,1,5]
//#Output: 2

import java.util.Arrays;

public class MaxCapacity {
    public static void main(String[] args) {
        int people = 3;
        int capa = 9;
        int[] weight = {5, 1, 5};
        int left=0;

        int maxlen=0;
        int sum=0;

            for (int right = 0; right < people; right++) {
                sum+=weight[right];

                while(sum>capa){
                    sum-=weight[left];
                    left++;
                }
                maxlen=Math.max(maxlen,right-left+1);
            }
        System.out.println(maxlen);
    }
}
