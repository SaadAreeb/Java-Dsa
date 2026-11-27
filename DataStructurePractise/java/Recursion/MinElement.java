package DataStructurePractise.java.Recursion;

public class MinElement {
    public static void main(String[] args) {
        int[]nums={5,7,1,3,8};
        int i=0;
        int min=Integer.MAX_VALUE;
        Min(nums,i,min);
    }
    static void Min(int[]nums,int i,int min){
        if(i>=nums.length){
            System.out.println(min);
            return;
        }
        if(nums[i]<min){
            min=nums[i];
        }
        Min(nums,i+1,min);
    }
}
