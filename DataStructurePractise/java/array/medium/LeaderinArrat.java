package DataStructurePractise.java.array.medium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//A leader in an array is an element whose value is strictly greater than all
// elements to its right in the given array. The rightmost element is always a
// . The elements in the leader array must appear in the order they appear in
// the nums array.
//
//Example 1
//
//Input: nums = [1, 2, 5, 3, 1, 2]
//Output: [5, 3, 2]
public class LeaderinArrat {
    public static void main(String[] args) {
        int [] arr={-3, 4, 5, 1, -4, -5};
        List<Integer> list=new ArrayList<>();

        if(arr==null || arr.length==0){
            System.out.println(list);
        }
        int right=arr[arr.length-1];
        list.add(right);

        for(int i= arr.length-2;i>=0;i--) {
            if (right < arr[i]) {
                list.add(arr[i]);
               right=arr[i];
            }
        }
        Collections.reverse(list);


        System.out.println(list);
    }
}
