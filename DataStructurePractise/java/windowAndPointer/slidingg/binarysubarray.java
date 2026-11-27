package DataStructurePractise.java.windowAndPointer.slidingg;

public class binarysubarray {
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 0, 1};
        int goal = 2;
        int count = 0;
        int sum = 0;
        int l = 0;
        int r = 0;
if(goal<0){
    System.out.println(0);
}
        while (r < arr.length) {
            sum+=arr[r];
            while(sum>goal){
                sum=sum-arr[l];
                l=l+1;
            }
            count=count+(r-l+1);
            r=r+1;
        }
        System.out.println(count);
    }
}