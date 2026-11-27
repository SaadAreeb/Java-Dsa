package delloite;

import java.util.Arrays;
//Every decimal number can be changed into its binary form. Suppose your computer
// has it’s own CoronaVirus, that eats binary digits from the right side of a
// number. Suppose a virus has 6 spikes, it will eat up 6 LSB binary digits in
// your numbers.

//You will have a bunch of numbers, and your machine will have a virus with n
// spikes, you have to calculate what will be the final situation of the final
// numbers.

public class covidVirus {
    public static void main(String[] args) {
        int n=5;
        int virus=2;
        int[]nums=new int[n];
        int result=0;
        Arrays.fill(nums,1);
        for(int i=1;i<n;i++){
            nums[i]+=i;
        }
        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] >> virus;
        }

        System.out.println(Arrays.toString(nums));
    }
}
