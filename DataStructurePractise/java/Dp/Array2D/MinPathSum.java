package DataStructurePractise.java.Dp.Array2D;

public class MinPathSum {
    public static void main(String[] args) {
        int[][]grid={{1,3,1},
                     {1,5,1},
                     {4,2,1}
        };
        int m=grid.length;
        int n=grid[0].length;
        System.out.println(min(grid,0,0,m,n));

    }
    static int min(int[][]grid,int row,int col,int m,int n){
        if(row>=m || col>=n) return Integer.MAX_VALUE;
        if(row==m-1 && col==n-1) return grid[row][col];

        int right=min(grid,row,col+1,m,n);
        int down=min(grid,row+1,col,m,n);

        return grid[row][col]+Math.min(right,down);
    }
}


