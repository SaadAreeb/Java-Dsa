package DataStructurePractise.java.array.medium;

//Input: nums = [1,2,3]
//Output: [1,3,2]

import java.util.Arrays;

public class NextPermutation {
    public static void main(String[] args) {
        int[]arr={1,2,3};
        int pivot=-1;

        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot == -1) {
            int start=0;
            int end=arr.length-1;
            while(arr[start]<arr[end]){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
        }
        for(int i=arr.length-1;i>=0;i--){
            if(arr[pivot]<arr[i]){
                int temp=arr[i];
                arr[i]=arr[pivot];
                arr[pivot]=temp;
                break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
