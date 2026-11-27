package DataStructurePractise.java.Recursion;

public class search {
    public static void main(String[] args) {
        int[]nums={5,7,1,3,8};
        int target=8;
        int i=0;

        System.out.println(find(nums,target,i));
    }
    static int find(int[]nums,int target,int i){
        if(i>=nums.length){
            return -1;
        }
        if(nums[i]==target){
            return i;

        }
         return find(nums,target,i+1);
    }

}
