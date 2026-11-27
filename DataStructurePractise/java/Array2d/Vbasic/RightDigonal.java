package DataStructurePractise.java.Array2d.Vbasic;

public class RightDigonal {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        for(int row=0;row< arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(row==col){
                    System.out.println(arr[row][col]);
                }
            }
        }
    }
}
