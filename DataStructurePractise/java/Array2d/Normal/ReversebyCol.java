package DataStructurePractise.java.Array2d.Normal;

public class ReversebyCol {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int col = 0; col < arr[0].length; col++) {
            int start = 0;
            int end = arr.length - 1;

            while (start < end) {
                int temp = arr[start][col];
                arr[start][col] = arr[end][col];
                arr[end][col] = temp;
                start++;
                end--;
            }
        }
            for (int row = 0; row < arr.length; row++) {
                for (int col = 0; col < arr[row].length; col++) {
                    System.out.print(arr[row][col] + " ");
                }
                System.out.println();
            }
        }
    }

