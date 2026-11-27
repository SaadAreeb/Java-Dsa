package DataStructurePractise.java.Recursion.Backtrack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ratinmaze {
    public static void main(String[] args) {
        int[][]maze={
                {1,0,0,0},
                {1,1,0,1},
                {1,1,0,0},
                {0,1,1,1}
        };
        int n=maze.length;
        int row=0;
        int col=0;
        int Rdest=n-1;
        int Cdest=n-1;

        ArrayList<String>ans=new ArrayList<>();
        boolean[][]visited=new boolean[n][n];
        String path="";

        if(maze[0][0]==0 || maze[n-1][n-1]==0){
            System.out.println(ans);
        }
        Collections.sort(ans);
        solve(maze,n,row,col,Rdest,Cdest,ans,visited,path);

    }
    static boolean isSafeToMove(int newRow,int newCol,int n,
                                int[][]maze,boolean[][]visited){

        if(newRow<0 || newRow>=n || newCol<0 || newCol>=n){
            return false;
        }

        else if(maze[newRow][newCol]==0) {
            return false;
        }
        else if(visited[newRow][newCol]==true){
            return false;
        }
      else
        return true;
    }
    static void solve(int[][]maze,int n,int row,int col,int Rdest,int Cdest,
                      ArrayList<String>ans,boolean[][]visited,String path){

        //base case
        if(row==Rdest && col==Cdest){
            ans.add(path);
            System.out.println(path);

            return;
        }

        visited[row][col]=true;


        //up
        int newRow=row-1;
        int newCol=col;
        if(isSafeToMove(newRow,newCol,n,maze,visited)){
            solve(maze,n,newRow,newCol,Rdest,Cdest,ans,visited,path+"U");
        }
        //down
        newRow=row+1;
        newCol=col;
        if(isSafeToMove(newRow,newCol,n,maze,visited)){

            solve(maze,n,newRow,newCol,Rdest,Cdest,ans,visited,path+"D");
        }
        //left
         newRow=row;
         newCol=col-1;
        if(isSafeToMove(newRow,newCol,n,maze,visited)){

            solve(maze,n,newRow,newCol,Rdest,Cdest,ans,visited,path+"L");
        }
        //right
         newRow=row;
       newCol=col+1;
        if(isSafeToMove(newRow,newCol,n,maze,visited)){

            solve(maze,n,newRow,newCol,Rdest,Cdest,ans,visited,path+"R");
        }

        //BAcktrack
        visited[row][col]=false;

    }
}
