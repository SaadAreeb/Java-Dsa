package DataStructurePractise.java.Array2d.Normal;

public class Reverserow {
    public static void main(String[] args) {
        int[][]arr={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

         for(int row= 0;row< arr.length;row++){
             int start=0;
             int end=arr[row].length-1;

             while(end>start){
                 int temp=arr[row][start];
                 arr[row][start]=arr[row][end];
                 arr[row][end]= temp;
                 start++;
                 end--;
             }
             for(int col=0;col<arr[row].length;col++){
                 System.out.print(arr[row][col]+" ");
             }
             System.out.println();
         }
    }
}
