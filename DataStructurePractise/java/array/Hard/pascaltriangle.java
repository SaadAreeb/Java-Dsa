package DataStructurePractise.java.array.Hard;

//Input: numRows = 5
//Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]

import java.util.ArrayList;
import java.util.*;

public class pascaltriangle {
    public static void main(String[] args) {

      int rows=5;

      List<List<Integer>>main=new ArrayList<>();
      for(int i=0;i<rows;i++){
          List<Integer>row=new ArrayList<>();
          for(int j=0;j<=i;j++){
              if(j==0 || j==i){
                row.add(1);
              }
              else{
                  List<Integer>prev=main.get(i-1);
                  row.add(prev.get(j-1)+prev.get(j));
              }
          }
          main.add(row);
      }
        System.out.println(main);

    }
}
