package DataStructurePractise.java.windowAndPointer.slidingg;

public class maxCardPoint {
    public static void main(String[] args) {
        int[]nums={1,2,3,4,5,6,7};
        int k=3;
        int lsum=0;
        int rsum= 0;
        int rindex=nums.length-1;

        int maxsum=0;

        for(int i=0;i<k;i++){
         lsum+=nums[i];
         maxsum=lsum;
        }
        for(int i=k-1;i>=0;i--){
            lsum-=nums[i];
            rsum+=nums[rindex];
            rindex--;

            maxsum=Math.max(maxsum,lsum+rsum);
        }
        System.out.println(maxsum);
    }
}
