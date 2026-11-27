package DataStructurePractise.java.Array2d.Vbasic;

public class search {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int target=3;
        for(int row=0;row<arr.length;row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if(arr[row][col]==target){
                    System.out.println(row);
                    System.out.println(col);
                }
            }
        }
    }
}

