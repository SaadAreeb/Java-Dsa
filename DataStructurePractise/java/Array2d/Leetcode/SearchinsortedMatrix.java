package DataStructurePractise.java.Array2d.Leetcode;

public class SearchinsortedMatrix {
    public static void main(String[] args) {

            int[][] arr = {
                    {1, 4, 7, 11},
                    {2, 5, 8, 12},
                    {3, 6, 9, 16},
                    {10, 13, 14, 17}
            };

            int target = 6;

            int row = 0;
            int col = arr[0].length - 1;

            while (row < arr.length && col >= 0) {

                if (arr[row][col] == target) {
                    System.out.println("Found at = " + row + " , " + col);
                    return;
                } else if (target < arr[row][col]) {
                    col--;
                } else {
                    row++;
                }
            }

            System.out.println("Not Found");
        }
    }
