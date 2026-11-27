package DataStructurePractise.java.array.medium;

//Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
//Output: [[1,6],[8,10],[15,18]]
//Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
import java.util.*;
public class MergeIntervals {
    public static void main(String[] args) {
        int[][] arr = {{1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        };
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        int[][] result = new int[arr.length][2];
        int index = 0;
        int start = arr[0][0];
        int end = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (end >= arr[i][0]) {
                end = Math.max(end, arr[i][1]);
            } else {
                result[index][0] = start;
                result[index][1] = end;
                index++;

            start = arr[i][0];
            end = arr[i][1];
        }
        }
        result[index][0] = start;
        result[index][1] = end;

        for (int i = 0; i <= index; i++) {
            System.out.println(Arrays.toString(result[i]));
        }
    }
}

