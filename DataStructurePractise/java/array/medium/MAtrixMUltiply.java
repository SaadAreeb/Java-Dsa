package DataStructurePractise.java.array.medium;

import java.util.Arrays;

public class MAtrixMUltiply {
    public static void main(String[] args) {
        int[][]arr={
                {1,1,1},
                {1,0,1},
                {1,1,1}
        };
        int[][]multi=new int[arr.length][arr.length];
        for(int i=0;i< arr.length;i++){
            for(int j=0;j<arr.length;j++){
                for(int k=0;k< arr.length;k++){
                    multi[i][j]=arr[i][k]*arr[k][j];
                }
            }
        }
        System.out.println(Arrays.deepToString(multi));
    }
}
