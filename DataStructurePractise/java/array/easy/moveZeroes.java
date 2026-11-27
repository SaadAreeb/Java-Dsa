package DataStructurePractise.java.array.easy;
import java.util.*;

//Input: nums = [0,1,0,3,12]
//Output: [1,3,12,0,0]

public class moveZeroes {
    static void moving(int[]arr){
        int start=0;
        for(int i=0;i< arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[start];
                arr[start]=temp;
                start++;
            }
        }
    }

    public static void main(String[] args) {
        int[]arr={0,1,0,3,12};
        moving(arr);
        System.out.println(Arrays.toString((arr)));
}
}
