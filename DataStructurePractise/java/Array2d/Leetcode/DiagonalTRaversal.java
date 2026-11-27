package DataStructurePractise.java.Array2d.Leetcode;

// output= 1
//         2 4
//         7 5 3
//         6 8
//         9

import java.util.ArrayList;
import java.util.List;

public class DiagonalTRaversal {
        public static void main(String[] args) {

            int[][] arr = {
                    {1,2,3},
                    {4,5,6},
                    {7,8,9}
            };


            int rows = arr.length;
            int cols = arr[0].length;

            for(int d = 0; d < rows + cols - 1; d++) {

                for(int row = 0; row < rows; row++) {

                    int col = d - row;

                    if(col >= 0 && col < cols) {

                        System.out.print(arr[row][col] + " ");
                    }
                }

                System.out.println();
            }
        }

}
