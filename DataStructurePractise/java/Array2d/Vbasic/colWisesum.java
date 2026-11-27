package DataStructurePractise.java.Array2d.Vbasic;

public class colWisesum {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        for(int row=0;row<arr.length;row++){
            int sum =0;
            for(int col=0;col<arr[row].length;col++){
                sum+=arr[col][row];

            }
            System.out.println(sum);
        }
    }
}
