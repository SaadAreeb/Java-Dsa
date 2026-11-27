package DataStructurePractise.java.Recursion;

public class maxElement {
    public static void main(String[] args) {
        int[]nums={3,9,1,2,5};
        int i=0;
        int max=0;
        Max(nums,max,i);


    }
    static void Max(int[]nums,int max,int i){
        if(i>= nums.length){
            System.out.println(max);
            return;
        }
        if(nums[i]>max) {
            max = nums[i];
        }
        Max(nums,max,i+1);
    }
}
