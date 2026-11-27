package DataStructurePractise.java.Array2d.Vbasic;

public class print {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        //row 1
        System.out.println("Row 1 = ");
        for(int col=0;col<arr.length;col++){
            System.out.print(arr[0][col]+" ");
        }
        System.out.println();

        //Row 2
        System.out.println("Row 2 = ");
        for(int col=0;col< arr.length;col++){
            System.out.print(arr[1][col]+" ");
        }
        //Row 3
        System.out.println("Row 3 = ");
        for(int col=0;col< arr.length;col++){
            System.out.print(arr[2][col]+" ");
        }
//col 1
        System.out.println(" ");
        System.out.println("Col 1 = ");
        for(int row=0;row<arr.length;row++){
            System.out.println(arr[row][0]+" ");
        }
        System.out.println();

        //col 2
        System.out.println("Col 2 = ");
        for(int row=0;row<arr.length;row++){
            System.out.println(arr[row][1]+" ");
        }
        System.out.println();
        //Row 3
        System.out.println("Col 3 = ");
        for(int row=0;row<arr.length;row++){
            System.out.println(arr[row][2]+" ");
        }
        System.out.println();
    }
}
