package DataStructurePractise.java.Greedy;

public class jumpGame {
    public static void main(String[] args) {
        int [] nums ={2,3,1,1,4};

        int start=0;

        for(int i=0;i< nums.length;i++){
            if(i>start){
                System.out.println(false);
            }
            start=Math.max(start,i+nums[i]);
        }
        System.out.println(true);
    }
}
