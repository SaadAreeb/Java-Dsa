package DataStructurePractise.java.array.easy;


//Input: digits = [1,2,3]
//Output: [1,2,4]
//Explanation: The array represents the integer 123.
//Incrementing by one gives 123 + 1 = 124.
//Thus, the result should be [1,2,4].

import java.util.Arrays;

public class PlusOne {
    static int[] one(int[]arr){
        int n=arr[arr.length-1];

        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]<9){
                arr[i]++;
                return arr;
            }
            // agar saare elements 9 ho jaye to new array banana padega
            arr[i]=0;
        }// first index pe 1 dalenge because 999 + 1 = 1000
        int[]Plus=new int[arr.length+1];
        Plus[0]=1;
        return Plus;
    }

    public static void main(String[] args) {
        int[]arr={1,2,9};
        int n=arr[arr.length-1];
        System.out.println(Arrays.toString(one(arr)));
    }
}
