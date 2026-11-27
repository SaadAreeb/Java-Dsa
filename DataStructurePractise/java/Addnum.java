package DataStructurePractise.java;
import java.util.*;

public class Addnum {
    public static void main(String[] args) {
       int n=28;
       int k=5;

       int sum=0;


       int[]nums=new int[k];
       Arrays.fill(nums,1);

       for(int i=1;i<k;i++){
           nums[i]+=i;
       }
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
       nums[k-1]+=n-sum;

        System.out.println(Arrays.toString(nums));
        System.out.println(sum);
    }
}
