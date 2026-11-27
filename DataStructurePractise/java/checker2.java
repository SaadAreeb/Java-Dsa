package DataStructurePractise.java;

public class checker2 {
    public static void main(String[] args) {

        int[] nums = {1,2,3,4,5};
        int sum = 0;
        int point=0;
        for (int i = point+1; i < nums.length; i++) {
            sum=0;
            sum+=nums[i];
             point++;
        }
        System.out.println(sum);
    }
}
