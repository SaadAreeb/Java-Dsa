package DataStructurePractise.java.BinarySearch;

//Input : n= 4, nums = [1,2,2,3], x = 2
//Output:3
//Explanation:
//Index 3 is the smallest index such that arr[3] > x.

public class upperBound {
    public static void main(String[] args) {

        int[]nums={1,2,2,3};
        int x=2;
        System.out.println(bsearch(nums,x));

    }
    static int bsearch(int[] nums,int x){
        for(int i=0;i<nums.length;i++){
            if( x< nums[i]){
                return i;
            }
        }
        return -1;
    }
}
