package DataStructurePractise.java.array.easy;

import java.util.Arrays;

public class rotateArray {
    static int[] rotate(int[]arr){
        int k=3;
        k=k% arr.length;
        int[]rotated=new int[arr.length];
        for(int i=0;i<arr.length;i++){
rotated[i]=arr[(i+k)% arr.length];
        }
        return rotated;
    }
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6,7};
        System.out.println(Arrays.toString(rotate(arr)));
    }
}
