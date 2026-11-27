package DataStructurePractise.java.Greedy;

public class Jump2 {
    public static void main(String[] args) {
        int[]nums={2,3,1,1,4};

        int start=0;
        for(int i=0;i< nums.length;i++){
            if(i>start){
                break;
            }
            if(start<nums[i]+i){
                start=nums[i]+i;
            }
        }
    }
}
