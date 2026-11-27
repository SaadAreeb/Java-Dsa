package DataStructurePractise.java.array.medium;

//Input: height = [1,8,6,2,5,4,8,3,7]
//Output: 49

public class ContainerwithMostWater {
    public static void main(String[] args) {
        int[] arr = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int left=0;
        int right= arr.length-1;
        int maxArea=0;
        while(left<right){
            int length=right-left;
            int breadth=Math.min(arr[left],arr[right]);
            int area=length*breadth;
            maxArea = Math.max(maxArea, area);

            if (arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println(maxArea);
        }
    }

