package DataStructurePractise.java.Array2d.Leetcode;


//7 4 1
//8 5 2
//9 6 3
public class Roattionby90 {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
          // TRANSPOSE
        // matrix ke andar change krne ke liye while use hoga
        for(int row=0;row< arr.length;row++){
            for(int col=row+1;col< arr.length;col++){
                int temp=arr[row][col];
                arr[row][col]=arr[col][row];
                arr[col][row]=temp;
            }
        }

        //reverse
        for(int row=0;row< arr.length;row++){
            int start=0;
            int end=arr.length-1;

            while(start<end){
                int temp=arr[row][start];
                arr[row][start]=arr[row][end];
                arr[row][end]=temp;

                start++;
                end--;
            }
        }
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                System.out.print(arr[row][col]);
            }
            System.out.println();
        }

    }
}
