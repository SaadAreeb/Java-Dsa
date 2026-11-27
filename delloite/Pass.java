package delloite;

import java.util.Arrays;

public class Pass {
    public static void main(String[] args) {
        int child=1;
        int pass=10;


        int[]nums=new int[child];


        for(int i=0;i<child;i++){
            nums[i]=1+i;
        }
        int value=nums[pass % child];
        System.out.println(value);
    }
}
