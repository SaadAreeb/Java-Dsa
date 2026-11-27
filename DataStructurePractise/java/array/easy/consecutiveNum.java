package DataStructurePractise.java.array.easy;

public class consecutiveNum {
    static int Consecutive(int[]nums){
        int count=0;
        int Maxcount=0;
        for(int i=1;i< nums.length;i++){
            if(nums[i]==1){
                count++;
                Maxcount=Math.max(count,Maxcount);
                }
else{
    count=0;
            }
            }
        return Maxcount;
    }
    public static void main(String[] args) {
        int []nums={1,0,1,1,0,1};
        System.out.println(Consecutive(nums));
    }
}
