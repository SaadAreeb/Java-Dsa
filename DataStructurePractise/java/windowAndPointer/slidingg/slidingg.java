package DataStructurePractise.java.windowAndPointer.slidingg;

public class slidingg {
    public static void main(String[] args) {
        int[]nums={-1,2,3,4,5,-1};
        int k=4;
        int l=0;
        int r=k-1;

        int sum=0;
        for(int i=0;i<k;i++) {
            sum += nums[i];
            System.out.println("first sum = " + sum);
        }
        int max=sum;

            while(r< nums.length-1){
                sum=sum-nums[l];
                System.out.println("first change = "+sum);
                l++;
                r++;
                sum=sum+nums[r];
                System.out.println("second change = "+sum);

            max=Math.max(max,sum);
        }

        System.out.println("Max = "+max);
    }
}
