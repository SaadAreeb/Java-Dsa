package DataStructurePractise.java.Recursion;

public class printarray {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6};
        int i=0;
        printArr(arr,i);
    }
  static void printArr(int[]arr,int i){
            if(i>=arr.length){
                return;
        }
            //processing
      System.out.println(arr[i]);
            printArr(arr,i+1);
   }
 }
