package DataStructurePractise.java.Array2d.Vbasic;

public class MaxElement {
    public static void main(String[] args) {
        int[][] arr = {
                {99,2,3},
                {4,5,6},
                {7,8,9}
        };
        int max=arr[0][0];
        for(int row=0;row<arr.length;row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (max < arr[row][col]) {
                    max = arr[row][col];
                }
            }
        }
        System.out.println(max);
    }
}
