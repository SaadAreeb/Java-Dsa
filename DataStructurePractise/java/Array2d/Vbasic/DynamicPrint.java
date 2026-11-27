package DataStructurePractise.java.Array2d.Vbasic;

public class DynamicPrint {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        //print row
        for (int col = 0; col < arr.length; col++) {
            System.out.print(arr[0][col]);
        }
        System.out.println(" ");
        for (int col = 0; col < arr.length; col++) {
            System.out.print(arr[arr.length - 2][col]);
        }
        System.out.println(" ");
        for (int col = 0; col < arr.length; col++) {
            System.out.print(arr[arr.length - 1][col]);
        }
        System.out.println();
        System.out.println("-------*-------");
        System.out.println("Col wise");
        System.out.println("-------*-------");

        //print col
        for (int row = 0; row < arr.length; row++) {
            System.out.print(arr[row][0]);
        }
        System.out.println();
        for (int row = 0; row < arr.length; row++) {
            System.out.print(arr[row][arr.length-2]);
        }
        System.out.println();
        for (int row = 0; row < arr.length; row++) {
            System.out.print(arr[row][arr.length-1]);
        }
    }
}
