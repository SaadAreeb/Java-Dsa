package Cognizant;

//You have a sorted box of numbers stored in an integer array A, and you want to find
//all the "mini boxes" (subarrays) that meet a special rule. This rule says that the sum
//of the smallest and biggest number in each mini box must be less than or equal to a
//given number X. Since the original box is already sorted, the smallest number is
//always at the beginning, and the biggest one is at the end of each mini box you
//create. Your task is to find and return an integer value representing the number of
//mini boxes that can be made while following the rule.

// input1: An integer N, representing the size of the array.
// input2: An integer X, representing the comparison value.
//Int x=5;
// input3: An integer array A, representing the sorted box of numbers.
//int[] A={1,3,5,8} ;
public class MinBox {
    public static void main(String[] args) {
        int[] A={-4,-2,0,2,4,6};
        int N=A.length;
        int x=5;
        int count=0;
        int left=0;
        int right=N-1;

        while (left<=right){
            if(A[left]+A[right]<=x){
                count+=right-left+1;
                left++;
            }
            else{
                right--;
            }
        }

        System.out.println(count);
    }
}
