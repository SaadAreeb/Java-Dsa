package DataStructurePractise.java.Greedy;

//https://leetcode.com/problems/assign-cookies/description/

import java.util.Arrays;

public class Cokie {
    public static void main(String[] args) {
        int[]cokieSize={4,2,1,2,1,3};
        int[]consumer={1,5,3,3,4};

        Arrays.sort(cokieSize);
        System.out.println(Arrays.toString(cokieSize));
        Arrays.sort(consumer);
        System.out.println(Arrays.toString(consumer));

        int cokielength=cokieSize.length;
        int consumerlength=consumer.length;

        int cokiePointer=0;
        int consumerPointer=0;

        while(cokiePointer<cokielength){
            if(cokieSize[cokiePointer]>=consumer[consumerPointer]){
                consumerPointer++;
            }
            cokiePointer++;
        }

        System.out.println(consumerPointer);
    }
}
