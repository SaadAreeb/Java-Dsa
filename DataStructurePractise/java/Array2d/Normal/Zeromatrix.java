package DataStructurePractise.java.Array2d.Normal;

public class Zeromatrix {
    public static void main(String[] args) {
        int[][]arr={
                {1,1,1},
                {1,0,1},
                {1,1,1}
        };
        int rows= arr.length;
        int cols=arr[0].length;

        int[] rowArray = new int[rows];
        int[] colArray = new int[cols];

        for(int row=0;row<rows;row++){
            for(int col=0;col<cols;col++){
                if(arr[row][col]==0){

                    rowArray[row]=1;
                    colArray[col]=1;
                }
            }
        }
        for(int row=0;row<rows;row++){
            for(int col=0;col<cols;col++) {
                if(rowArray[row]==1 || colArray[col]==1){
                    arr[row][col]=0;
                }
            }
        }
        for(int row=0;row<rows;row++) {
            for (int col = 0; col < cols; col++) {
                System.out.print(arr[row][col]+" ");
            }
            System.out.println();
        }
    }
}

