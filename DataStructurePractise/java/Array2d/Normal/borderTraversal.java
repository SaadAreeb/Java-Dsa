package DataStructurePractise.java.Array2d.Normal;

public class borderTraversal {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
           int rows=arr.length;
           int cols=arr[0].length;

           for(int col=0;col< cols;col++){
               System.out.print(arr[0][col]+" ");
           }
        System.out.println();
           for(int row=1;row<rows;row++){
               System.out.println("    "+arr[row][cols-1]);
           }

           for(int col=cols-2;col>=0;col--){
               System.out.print(arr[rows-1][col]+" ");
           }
        for(int row = rows - 2; row >= 1; row--) {

            System.out.print(arr[row][0] + " ");
        }
    }
}
