package DataStructurePractise.java.Recursion;

public class Fibonaci {
    public static void main(String[] args) {
        int n=5;
        System.out.println(isFibo(n));
    }
    static int isFibo(int n){
        if(n<=1){
            return n;
        }
        return isFibo(n-1)+isFibo(n-2);
    }
}
