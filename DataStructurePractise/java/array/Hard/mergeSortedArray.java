package DataStructurePractise.java.array.Hard;

//Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
//Output: [1,2,2,3,5,6]
//Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
//The result of the merge is [1,2,2,3,5,6] with the underlined
// elements coming from nums1.

import java.util.*;

public class mergeSortedArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter lengthof firt array = ");
        int one=sc.nextInt();
        int []nums1=new int[one];
        System.out.print("Enter Elements for nums1 = ");
        for(int a=0;a<one;a++){
            nums1[a]+=sc.nextInt();
        }
        System.out.print("NUmber of digits in nums1 = ");
        int m=sc.nextInt();

        System.out.print("Enter lengthof second array = ");
        int two=sc.nextInt();
        int []nums2=new int[two];
        System.out.println("Enter elements for nums2 = ");
        for(int a=0;a<two;a++){
            nums2[a]+=sc.nextInt();
        }

        System.out.print("Number of digits in nums2");
        int n= sc.nextInt();

//        int []result=new int[m+n];
//        int i=0; // for nums1
//        int j=0; // for nums2
//        int k=0; // for new array
//
//        while(i<m && j<n) {
//            if (nums1[i] <= nums2[j]) {
//                result[k] = nums1[i];
//                i++;
//            } else {
//                result[k] = nums2[j];
//                j++;
//            }
//            k++;
//        }
//        while(i<m){
//          result[k]=nums1[i];
//          i++;
//          k++;
//        }
//        while(j<n){
//            result[k]=nums2[j];
//            j++;
//            k++;
//        }
//        Arrays.sort(result);
//
//        System.out.println(Arrays.toString(result));



        //optimal
        System.out.println();
        System.out.println();
        int i=m-1;
        int j=n-1;
        int k=m+n-1;

        while(i>=0 && j>=0){
            if(nums1[i]>nums2[j]){
                  nums1[k]=nums1[i];
                  i--;
            }
            else{
                nums1[k]=nums2[j];
                j--;
            }
            k--;
        }
        while(j>=0){
            nums1[k]=nums2[j];
            j--;
            k--;
        }
        System.out.println(Arrays.toString(nums1));
    }
}
