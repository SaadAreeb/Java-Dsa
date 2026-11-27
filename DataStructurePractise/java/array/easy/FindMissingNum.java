package DataStructurePractise.java.array.easy;
import java.util.*;

public class FindMissingNum {
static int[] missingNum(int[]arr){
    int k= arr.length;
    int missing=k*(k+1)/2;
    int sum=0;
    for(int i=0;i<arr.length;i++){
        sum+=arr[i];
    }
    int result=missing-sum;
    int[] complete=new int[arr.length+1];
    for (int i = 0; i < arr.length; i++) {
        complete[i] = arr[i];
    }
    complete[arr.length] =result;

    return complete;
}
    public static void main(String[] args) {
        int[]arr={0, 1, 2, 4, 5, 6};
        System.out.println(Arrays.toString(missingNum(arr)));
    }
}
