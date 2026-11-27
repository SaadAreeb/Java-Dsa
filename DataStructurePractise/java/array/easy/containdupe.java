package DataStructurePractise.java.array.easy;

public class containdupe {
    public static void main(String[] args) {
        int[]nums={1,2,3,4};

        int start=0;
        int end=nums.length-1;
for(int i=0;i< nums.length;i++){
    for(int j=i;j< nums.length-1;j++){
       // System.out.println(nums[i]+"=="+nums[j]);
        if(nums[i]==nums[j]){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
}


    }
}
