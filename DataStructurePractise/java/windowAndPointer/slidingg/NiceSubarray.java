package DataStructurePractise.java.windowAndPointer.slidingg;

public class NiceSubarray {
    public static void main(String[] args) {
        int[] nums = {2,2,2,1,2,2,1,2,2,2};
        int k = 2;

        int r=0;
        int l=0;
        int count=0;
        int oddcount=0;

        if(k<0){
            System.out.println(0);
        }

        for(;r< nums.length;r++) {
            if (nums[r] % 2 != 0) {
                oddcount++;
            }
            while (oddcount > k) {
                if (nums[l] % 2 != 0) {
                    oddcount--;
                }
                l++;
            }
            count+=r-l+1;
        }
        System.out.println(count);
    }
}
