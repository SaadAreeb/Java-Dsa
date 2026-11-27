package DataStructurePractise.java.array.easy;
//Input: nums = [3,4,5,1,2]
//Output: true
//Explanation: [1,2,3,4,5] is the original sorted array.
//You can rotate the array by x = 2 positions to begin on the element of value 3: [3,4,5,1,2].

public class SortedRotated {
    static boolean check(int[]arr){
        int count=0;
        for(int i=0;i< arr.length;i++){
            System.out.println("Stuff = "+arr[i]+" and "+arr[(i+1)% arr.length]);
            if(arr[i]>arr[(i+1)% arr.length]){

                count++;
                System.out.println("count = "+count);
            }
            if(count>1){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[]arr={3,4,5,1,2};
        System.out.println(check(arr));
    }
}
