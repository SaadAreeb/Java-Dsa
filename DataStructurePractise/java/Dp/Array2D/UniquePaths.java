package DataStructurePractise.java.Dp.Array2D;

public class UniquePaths {
    public static void main(String[] args) {
int m=3;
int n=2;

System.out.println(path(m,n,0,0));
    }
    static int path(int m,int n,int row,int col){
        if(row>=m || col>=n) return 0;
        if(row==m-1 || col==n-1) return 1;

        int right=path(m,n,row,col+1);
        int down=path(m,n,row+1,col);
        return right+down;

    }
}
