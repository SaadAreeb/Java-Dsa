package DataStructurePractise.java.Array2d.Vbasic;

public class CountEvenNum {
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int count=0;
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]%2==0){
                    count++;
                    System.out.println(arr[row][col]);
                }
            }
        }
        System.out.println("Count is = "+count);
    }
}
