package DataStructurePractise.java.array.easy;
import java.util.*;
public class undoRotate {
    static int[] rotate(int[]arr){
        int k=3;
        k=k% arr.length;
        int[]rotated=new int[arr.length];
        for(int i=0;i< arr.length;i++){
            rotated[(i+k)% arr.length]=arr[i];
        }
        return rotated;
    }
    public static void main(String[] args) {
        int[]arr={4, 5, 1, 2, 3};
        System.out.println(Arrays.toString(rotate(arr)));
    }
}
