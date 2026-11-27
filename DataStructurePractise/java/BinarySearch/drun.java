package DataStructurePractise.java.BinarySearch;

public class drun {
    public static void main(String[] args) {
        int[]nums={1,2,1,3,5,6,4};
        int start =0;
        int end = nums.length-1;
        int max =0;
        while (start<end){
            if(nums[start]>nums[end]){
                max=start;
            }
            else{
                max=end;
            }
            start++;
            //end--;
        }
        System.out.println(max);
    }
}
