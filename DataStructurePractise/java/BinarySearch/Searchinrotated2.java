package DataStructurePractise.java.BinarySearch;

//Input: nums = [2,5,6,0,0,1,2], target = 0
//Output: true

public class Searchinrotated2 {
    public static void main(String[] args) {
        int[]nums={2,5,6,0,0,1,2};
        int target=9;
        System.out.println(result(nums,target));
    }

    static boolean result(int[]nums,int target){
        //Arrays.sort(nums);
        int start=0;
        int end=nums.length-1;

        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                return true;
            }
            for(int i=0;i< nums.length;i++){
                if(target>nums[mid]){
                    start=mid+1;
                    if(target==nums[i]){
                        return true;
                    }
                }
                else{
                    end=mid-1;
                    if(target==nums[i]){
                        return true;
                    }
                }

            }
        }
        return false;

    }
}
